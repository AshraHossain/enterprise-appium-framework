package com.qa.constants;

/**
 * AppConstants — application-wide string constants.
 * Avoids magic strings scattered across the codebase.
 */
public final class AppConstants {

    private AppConstants() {}

    // App packages
    public static final String WDIO_PACKAGE = "com.wdiodemoapp";
    public static final String SETTINGS_PACKAGE = "com.android.settings";
    public static final String IOS_SETTINGS_BUNDLE = "com.apple.Preferences";

    // Timeout defaults (seconds)
    public static final int SHORT_WAIT = 5;
    public static final int MEDIUM_WAIT = 15;
    public static final int LONG_WAIT = 30;
    public static final int VERY_LONG_WAIT = 60;

    // Test data keys
    public static final String VALID_EMAIL = "alice@example.com";
    public static final String VALID_PASSWORD = "10203040";

    // Feature tags
    public static final String TAG_SMOKE = "@smoke";
    public static final String TAG_REGRESSION = "@regression";
    public static final String TAG_ANDROID = "@android";
    public static final String TAG_IOS = "@ios";
    public static final String TAG_WDIO = "@wdio";
    public static final String TAG_SETTINGS = "@settings";

    // Report labels
    public static final String REPORT_TITLE = "Enterprise Appium Framework";
    public static final String REPORT_NAME = "Mobile Automation Test Report";
}
