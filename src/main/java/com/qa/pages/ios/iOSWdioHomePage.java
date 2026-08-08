package com.qa.pages.ios;

import com.qa.pages.BasePage;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;

/**
 * iOSWdioHomePage — Page Object for WDIO Demo App home screen (iOS).
 * Uses @iOSXCUITFindBy for iOS-specific locators.
 */
public class iOSWdioHomePage extends BasePage {

    @iOSXCUITFindBy(accessibility = "Home")
    private WebElement homeTab;

    @iOSXCUITFindBy(accessibility = "WebdriverIO Logo")
    private WebElement wdioLogo;

    @iOSXCUITFindBy(accessibility = "Login")
    private WebElement loginTab;

    @iOSXCUITFindBy(accessibility = "Swipe")
    private WebElement swipeTab;

    @iOSXCUITFindBy(accessibility = "Forms")
    private WebElement formsTab;

    // ================================================================
    // ACTIONS
    // ================================================================

    public iOSWdioHomePage tapLoginTab() {
        log.info("Tapping Login tab (iOS)");
        click(loginTab);
        return this;
    }

    public iOSWdioHomePage tapSwipeTab() {
        log.info("Tapping Swipe tab (iOS)");
        click(swipeTab);
        return this;
    }

    public boolean isLogoDisplayed() {
        return isDisplayed(wdioLogo);
    }

    @Override
    public boolean isPageLoaded() {
        boolean loaded = isDisplayed(wdioLogo);
        log.info("iOS WDIO Home page loaded: {}", loaded);
        return loaded;
    }
}
