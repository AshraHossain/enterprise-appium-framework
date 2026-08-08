package com.qa.pages.android;

import com.qa.pages.BasePage;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

/**
 * AndroidWdioHomePage — Page Object for WDIO Demo App home screen (Android).
 * Uses @AndroidFindBy for Android-specific locators.
 */
public class AndroidWdioHomePage extends BasePage {

    // ================================================================
    // LOCATORS
    // ================================================================

    @AndroidFindBy(accessibility = "Home")
    private WebElement homeTab;

    @AndroidFindBy(accessibility = "WebdriverIO Logo")
    private WebElement wdioLogo;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@content-desc='Home-screen']")
    private WebElement homeScreen;

    @AndroidFindBy(accessibility = "Login")
    private WebElement loginTab;

    @AndroidFindBy(accessibility = "Swipe")
    private WebElement swipeTab;

    @AndroidFindBy(accessibility = "Drag")
    private WebElement dragTab;

    @AndroidFindBy(accessibility = "Forms")
    private WebElement formsTab;

    // ================================================================
    // ACTIONS
    // ================================================================

    public AndroidWdioHomePage tapLoginTab() {
        log.info("Tapping Login tab");
        click(loginTab);
        return this;
    }

    public AndroidWdioHomePage tapSwipeTab() {
        log.info("Tapping Swipe tab");
        click(swipeTab);
        return this;
    }

    public AndroidWdioHomePage tapDragTab() {
        log.info("Tapping Drag tab");
        click(dragTab);
        return this;
    }

    public AndroidWdioHomePage tapFormsTab() {
        log.info("Tapping Forms tab");
        click(formsTab);
        return this;
    }

    public boolean isLogoDisplayed() {
        return isDisplayed(wdioLogo);
    }

    // ================================================================
    // PAGE VERIFICATION
    // ================================================================

    @Override
    public boolean isPageLoaded() {
        boolean loaded = isDisplayed(homeScreen);
        log.info("WDIO Home page loaded: {}", loaded);
        return loaded;
    }
}
