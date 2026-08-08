package com.qa.core.driver;

import com.qa.config.ConfigManager;
import com.qa.config.FrameworkConfig;
import com.qa.enums.AppType;
import com.qa.exceptions.FrameworkException;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

/**
 * CapabilityManager builds platform-specific Appium capabilities.
 * Returns strongly-typed Options objects (UiAutomator2Options / XCUITestOptions)
 * using the Appium 9.x Java Client API.
 */
public class CapabilityManager {

    private static final Logger log = LogManager.getLogger(CapabilityManager.class);
    private static final FrameworkConfig config = ConfigManager.getConfig();

    private CapabilityManager() {}

    // =====================================================
    // ANDROID CAPABILITIES
    // =====================================================

    public static UiAutomator2Options getAndroidOptions(DeviceConfig device, AppType appType) {
        UiAutomator2Options options = new UiAutomator2Options();

        options.setDeviceName(device.getDeviceName());

        if (device.getUdid() != null && !device.getUdid().equalsIgnoreCase("auto")) {
            options.setUdid(device.getUdid());
        }

        options.setPlatformVersion(device.getPlatformVersion());
        options.setAutomationName(device.getAutomationName());
        options.setNoReset(device.isNoReset());
        options.setFullReset(device.isFullReset());
        options.setNewCommandTimeout(Duration.ofSeconds(device.getNewCommandTimeout()));

        // App selection
        switch (appType) {
            case WDIO_DEMO -> {
                String apkPath = resolveApkPath(config.androidWdioApkPath());
                if (new File(apkPath).exists()) {
                    options.setApp(apkPath);
                } else {
                    // App already installed — launch by package
                    options.setAppPackage(config.androidWdioPackage());
                    options.setAppActivity(device.getAppActivity() != null
                            ? device.getAppActivity()
                            : "com.wdiodemoapp.MainActivity");
                }
            }
            case SETTINGS -> {
                options.setAppPackage(config.androidSettingsPackage());
                options.setAppActivity(".Settings");
            }
        }

        // UiAutomator2 specific timeouts
        if (device.getAdbExecTimeout() > 0)
            options.setAdbExecTimeout(Duration.ofMillis(device.getAdbExecTimeout()));
        if (device.getUiautomator2ServerLaunchTimeout() > 0)
            options.setUiautomator2ServerLaunchTimeout(Duration.ofMillis(device.getUiautomator2ServerLaunchTimeout()));
        if (device.getUiautomator2ServerInstallTimeout() > 0)
            options.setUiautomator2ServerInstallTimeout(Duration.ofMillis(device.getUiautomator2ServerInstallTimeout()));

        // Parallel execution ports
        if (device.getSystemPort() > 0)
            options.setSystemPort(device.getSystemPort());
        if (device.getChromeDriverPort() > 0)
            options.setCapability("chromedriverPort", device.getChromeDriverPort());

        log.info("Android capabilities built for device: {}", device.getDeviceName());
        return options;
    }

    // =====================================================
    // iOS CAPABILITIES
    // =====================================================

    public static XCUITestOptions getIosOptions(DeviceConfig device, AppType appType) {
        XCUITestOptions options = new XCUITestOptions();

        options.setDeviceName(device.getDeviceName());

        if (device.getUdid() != null && !device.getUdid().equalsIgnoreCase("auto")) {
            options.setUdid(device.getUdid());
        }

        options.setPlatformVersion(device.getPlatformVersion());
        options.setAutomationName(device.getAutomationName());
        options.setNoReset(device.isNoReset());
        options.setFullReset(device.isFullReset());
        options.setNewCommandTimeout(Duration.ofSeconds(device.getNewCommandTimeout()));

        // App selection
        switch (appType) {
            case WDIO_DEMO -> options.setBundleId(config.iosWdioBundleId());
            case SETTINGS -> options.setBundleId(config.iosSettingsBundleId());
        }

        // WDA settings
        if (device.getWdaLocalPort() > 0)
            options.setWdaLocalPort(device.getWdaLocalPort());
        if (device.getWdaLaunchTimeout() > 0)
            options.setWdaLaunchTimeout(Duration.ofMillis(device.getWdaLaunchTimeout()));
        if (device.getWdaConnectionTimeout() > 0)
            options.setWdaConnectionTimeout(Duration.ofMillis(device.getWdaConnectionTimeout()));

        options.setUseNewWDA(device.isUseNewWDA());
        options.setShowXcodeLog(device.isShowXcodeLog());

        log.info("iOS capabilities built for device: {}", device.getDeviceName());
        return options;
    }

    // =====================================================
    // APPIUM SERVER URL
    // =====================================================

    public static URL getAppiumServerUrl() {
        try {
            String url = config.appiumServerUrl() + ":" + config.appiumServerPort();
            return new URL(url);
        } catch (MalformedURLException e) {
            throw new FrameworkException("Invalid Appium server URL in config", e);
        }
    }

    // =====================================================
    // HELPERS
    // =====================================================

    private static String resolveApkPath(String relativePath) {
        return System.getProperty("user.dir") + File.separator + relativePath;
    }
}
