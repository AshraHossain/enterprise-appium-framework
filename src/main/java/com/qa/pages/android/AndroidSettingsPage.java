package com.qa.pages.android;

import com.qa.pages.BasePage;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

/**
 * AndroidSettingsPage — Page Object for the Android Settings app.
 */
public class AndroidSettingsPage extends BasePage {

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Settings']")
    private WebElement settingsTitle;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Network & internet']")
    private WebElement networkAndInternetOption;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Connected devices']")
    private WebElement connectedDevicesOption;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Apps']")
    private WebElement appsOption;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Battery']")
    private WebElement batteryOption;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Display']")
    private WebElement displayOption;

    @AndroidFindBy(id = "com.android.settings:id/search_action_bar")
    private WebElement searchBar;

    // ================================================================
    // ACTIONS
    // ================================================================

    public AndroidSettingsPage tapNetworkAndInternet() {
        log.info("Tapping Network & internet");
        click(networkAndInternetOption);
        return this;
    }

    public AndroidSettingsPage tapApps() {
        log.info("Tapping Apps");
        click(appsOption);
        return this;
    }

    public AndroidSettingsPage tapBattery() {
        log.info("Tapping Battery");
        click(batteryOption);
        return this;
    }

    public AndroidSettingsPage tapDisplay() {
        log.info("Tapping Display");
        click(displayOption);
        return this;
    }

    public AndroidSettingsPage tapSearch() {
        click(searchBar);
        return this;
    }

    public boolean isSettingsTitleDisplayed() {
        return isDisplayed(settingsTitle);
    }

    // ================================================================
    // PAGE VERIFICATION
    // ================================================================

    @Override
    public boolean isPageLoaded() {
        boolean loaded = isDisplayed(settingsTitle);
        log.info("Android Settings page loaded: {}", loaded);
        return loaded;
    }
}
