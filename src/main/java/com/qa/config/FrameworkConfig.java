package com.qa.config;

import org.aeonbits.owner.Config;
import org.aeonbits.owner.Config.LoadPolicy;
import org.aeonbits.owner.Config.LoadType;
import org.aeonbits.owner.Config.Sources;

/**
 * Type-safe configuration interface bound to config.properties via Owner library.
 * All properties are automatically mapped — no manual getString() calls needed.
 */
@LoadPolicy(LoadType.MERGE)
@Sources({
    "system:properties",
    "system:env",
    "file:${user.dir}/src/main/resources/configs/config.properties"
})
public interface FrameworkConfig extends Config {

    @Key("platform")
    @DefaultValue("android")
    String platform();

    @Key("app.android.wdio")
    @DefaultValue("com.wdiodemoapp")
    String androidWdioPackage();

    @Key("app.android.settings")
    @DefaultValue("com.android.settings")
    String androidSettingsPackage();

    @Key("app.ios.wdio")
    @DefaultValue("com.wdiodemoapp")
    String iosWdioBundleId();

    @Key("app.ios.settings")
    @DefaultValue("com.apple.Preferences")
    String iosSettingsBundleId();

    @Key("app.android.wdio.path")
    String androidWdioApkPath();

    @Key("app.ios.wdio.path")
    String iosWdioIpaPath();

    @Key("appium.server.url")
    @DefaultValue("http://127.0.0.1")
    String appiumServerUrl();

    @Key("appium.server.port")
    @DefaultValue("4723")
    int appiumServerPort();

    @Key("implicit.wait")
    @DefaultValue("10")
    int implicitWait();

    @Key("explicit.wait")
    @DefaultValue("20")
    int explicitWait();

    @Key("page.load.timeout")
    @DefaultValue("30")
    int pageLoadTimeout();

    @Key("automation.name.android")
    @DefaultValue("UiAutomator2")
    String automationNameAndroid();

    @Key("automation.name.ios")
    @DefaultValue("XCUITest")
    String automationNameIos();

    @Key("parallel.execution")
    @DefaultValue("false")
    boolean parallelExecution();

    @Key("max.parallel.devices")
    @DefaultValue("2")
    int maxParallelDevices();

    @Key("retry.count")
    @DefaultValue("1")
    int retryCount();

    @Key("screenshot.on.failure")
    @DefaultValue("true")
    boolean screenshotOnFailure();

    @Key("screenshot.dir")
    @DefaultValue("reports/screenshots")
    String screenshotDir();

    @Key("extent.report.dir")
    @DefaultValue("reports/extent")
    String extentReportDir();

    @Key("allure.results.dir")
    @DefaultValue("target/allure-results")
    String allureResultsDir();

    @Key("environment")
    @DefaultValue("DEV")
    String environment();

    @Key("remote.execution")
    @DefaultValue("false")
    boolean remoteExecution();

    @Key("remote.hub.url")
    String remoteHubUrl();
}
