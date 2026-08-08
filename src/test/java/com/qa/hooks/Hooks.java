package com.qa.hooks;

import com.qa.config.ConfigManager;
import com.qa.core.factory.DriverFactory;
import com.qa.core.utils.ScreenshotUtils;
import com.qa.enums.AppType;
import com.qa.enums.Platform;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Hooks — Cucumber lifecycle hooks.
 *
 * @Before  — initializes the AppiumDriver before each scenario
 * @After   — quits the driver and attaches screenshots on failure
 *
 * The app type is resolved from the scenario tag:
 *   @wdio    → launches WDIO Demo App
 *   @settings → launches Settings App
 *   (default) → WDIO Demo App
 */
public class Hooks {

    private static final Logger log = LogManager.getLogger(Hooks.class);

    @Before(order = 1)
    public void setUp(Scenario scenario) {
        log.info("╔══════════════════════════════════════════════╗");
        log.info("  Scenario: {}", scenario.getName());
        log.info("  Tags: {}", scenario.getSourceTagNames());
        log.info("╚══════════════════════════════════════════════╝");

        Platform platform = Platform.fromString(ConfigManager.getConfig().platform());
        AppType appType = resolveAppType(scenario);

        DriverFactory.initDriver(platform, appType);
        log.info("Driver initialized for scenario: {}", scenario.getName());
    }

    @After(order = 1)
    public void tearDown(Scenario scenario) {
        log.info("Scenario '{}' — Status: {}", scenario.getName(), scenario.getStatus());

        if (scenario.isFailed()) {
            log.error("SCENARIO FAILED: {}", scenario.getName());
            if (DriverFactory.isDriverInitialized()) {
                try {
                    byte[] screenshot = ScreenshotUtils.captureScreenshotAsBytes();
                    scenario.attach(screenshot, "image/png", "Failure Screenshot");
                    ScreenshotUtils.attachScreenshotToAllure("Failure: " + scenario.getName());
                } catch (Exception e) {
                    log.warn("Could not capture screenshot: {}", e.getMessage());
                }
            }
        }

        DriverFactory.quitDriver();
        log.info("Driver session terminated for scenario: {}", scenario.getName());
    }

    @AfterStep
    public void afterStep(Scenario scenario) {
        // Optionally attach screenshot after every step (useful for debugging)
        // Uncomment to enable step-level screenshots:
        // if (DriverFactory.isDriverInitialized()) {
        //     byte[] screenshot = ScreenshotUtils.captureScreenshotAsBytes();
        //     scenario.attach(screenshot, "image/png", "Step Screenshot");
        // }
    }

    // ================================================================
    // HELPERS
    // ================================================================

    private AppType resolveAppType(Scenario scenario) {
        for (String tag : scenario.getSourceTagNames()) {
            if (tag.equalsIgnoreCase("@settings")) return AppType.SETTINGS;
            if (tag.equalsIgnoreCase("@wdio")) return AppType.WDIO_DEMO;
        }
        return AppType.WDIO_DEMO; // default
    }
}
