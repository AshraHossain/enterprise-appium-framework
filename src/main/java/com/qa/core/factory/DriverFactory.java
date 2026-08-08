package com.qa.core.factory;

import com.qa.config.ConfigManager;
import com.qa.config.FrameworkConfig;
import com.qa.core.driver.CapabilityManager;
import com.qa.core.driver.DeviceConfig;
import com.qa.core.driver.DeviceConfigLoader;
import com.qa.enums.AppType;
import com.qa.enums.Platform;
import com.qa.exceptions.FrameworkException;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.time.Duration;

/**
 * DriverFactory — manages AppiumDriver lifecycle using ThreadLocal.
 *
 * ThreadLocal ensures each parallel test thread gets its own driver instance,
 * preventing race conditions and cross-thread contamination.
 *
 * Usage:
 *   DriverFactory.initDriver(Platform.ANDROID, AppType.WDIO_DEMO);
 *   AppiumDriver driver = DriverFactory.getDriver();
 *   DriverFactory.quitDriver();
 */
public class DriverFactory {

    private static final Logger log = LogManager.getLogger(DriverFactory.class);
    private static final FrameworkConfig config = ConfigManager.getConfig();

    // ThreadLocal stores one driver per thread — critical for parallel execution
    private static final ThreadLocal<AppiumDriver> driverThreadLocal = new ThreadLocal<>();

    // Track device index per thread (set before initDriver for parallel runs)
    private static final ThreadLocal<Integer> deviceIndexThreadLocal = ThreadLocal.withInitial(() -> 0);

    private DriverFactory() {}

    /**
     * Initializes the AppiumDriver for the current thread.
     * Platform and AppType are resolved from config + method params.
     */
    public static void initDriver(Platform platform, AppType appType) {
        if (driverThreadLocal.get() != null) {
            log.warn("Driver already initialized for thread [{}]. Quitting existing session.", Thread.currentThread().getName());
            quitDriver();
        }

        int deviceIndex = deviceIndexThreadLocal.get();
        DeviceConfig deviceConfig = DeviceConfigLoader.getDevice(platform.getValue(), deviceIndex);

        log.info("Initializing {} driver | Thread: [{}] | Device: {} | App: {}",
                platform.getValue().toUpperCase(),
                Thread.currentThread().getName(),
                deviceConfig.getDeviceName(),
                appType.name());

        AppiumDriver driver = switch (platform) {
            case ANDROID -> createAndroidDriver(deviceConfig, appType);
            case IOS -> createIosDriver(deviceConfig, appType);
        };

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(config.implicitWait()));
        driverThreadLocal.set(driver);

        log.info("Driver initialized successfully. Session ID: {}", driver.getSessionId());
    }

    /**
     * Convenience overload — reads platform from config.properties.
     */
    public static void initDriver(AppType appType) {
        Platform platform = Platform.fromString(config.platform());
        initDriver(platform, appType);
    }

    /**
     * Returns the AppiumDriver for the current thread.
     */
    public static AppiumDriver getDriver() {
        AppiumDriver driver = driverThreadLocal.get();
        if (driver == null) {
            throw new FrameworkException(
                "Driver not initialized for thread [" + Thread.currentThread().getName() + "]. " +
                "Call DriverFactory.initDriver() before getDriver()."
            );
        }
        return driver;
    }

    /**
     * Returns AndroidDriver cast — use only when platform is Android.
     */
    public static AndroidDriver getAndroidDriver() {
        return (AndroidDriver) getDriver();
    }

    /**
     * Returns IOSDriver cast — use only when platform is iOS.
     */
    public static IOSDriver getIosDriver() {
        return (IOSDriver) getDriver();
    }

    /**
     * Quits the driver session and cleans up ThreadLocal.
     */
    public static void quitDriver() {
        AppiumDriver driver = driverThreadLocal.get();
        if (driver != null) {
            try {
                driver.quit();
                log.info("Driver session terminated for thread [{}]", Thread.currentThread().getName());
            } catch (Exception e) {
                log.warn("Error while quitting driver: {}", e.getMessage());
            } finally {
                driverThreadLocal.remove();
            }
        }
    }

    /**
     * Checks if a driver session is active for the current thread.
     */
    public static boolean isDriverInitialized() {
        return driverThreadLocal.get() != null;
    }

    /**
     * Sets the device index for the current thread.
     * Call this before initDriver() in parallel execution scenarios.
     * Typically invoked by TestNG DataProvider or parallel runner.
     */
    public static void setDeviceIndex(int index) {
        deviceIndexThreadLocal.set(index);
        log.debug("Device index set to {} for thread [{}]", index, Thread.currentThread().getName());
    }

    // ================================================================
    // PRIVATE DRIVER CREATION
    // ================================================================

    private static AndroidDriver createAndroidDriver(DeviceConfig device, AppType appType) {
        try {
            return new AndroidDriver(
                CapabilityManager.getAppiumServerUrl(),
                CapabilityManager.getAndroidOptions(device, appType)
            );
        } catch (Exception e) {
            throw new FrameworkException("Failed to create AndroidDriver for device: " + device.getDeviceName(), e);
        }
    }

    private static IOSDriver createIosDriver(DeviceConfig device, AppType appType) {
        try {
            return new IOSDriver(
                CapabilityManager.getAppiumServerUrl(),
                CapabilityManager.getIosOptions(device, appType)
            );
        } catch (Exception e) {
            throw new FrameworkException("Failed to create IOSDriver for device: " + device.getDeviceName(), e);
        }
    }
}
