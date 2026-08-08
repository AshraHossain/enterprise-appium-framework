package com.qa.core.driver;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

/**
 * POJO representing a single device entry from devices.json.
 * Works for both Android and iOS devices.
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class DeviceConfig {

    // Common
    private String deviceName;
    private String udid;
    private String platformVersion;
    private String automationName;
    private boolean noReset;
    private boolean fullReset;
    private int newCommandTimeout;

    // Android-specific
    private String appPackage;
    private String appActivity;
    private long adbExecTimeout;
    private long uiautomator2ServerLaunchTimeout;
    private long uiautomator2ServerInstallTimeout;
    private int systemPort;
    private int chromeDriverPort;

    // iOS-specific
    private String bundleId;
    private int wdaLocalPort;
    private long wdaLaunchTimeout;
    private long wdaConnectionTimeout;
    private boolean useNewWDA;
    private boolean showXcodeLog;
}
