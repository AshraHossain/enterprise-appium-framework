package com.qa.pages.android;

import com.qa.pages.BasePage;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

/**
 * AndroidWdioLoginPage — Page Object for WDIO Demo App Login screen (Android).
 */
public class AndroidWdioLoginPage extends BasePage {

    // ================================================================
    // LOCATORS
    // ================================================================

    @AndroidFindBy(accessibility = "input-email")
    private WebElement emailInput;

    @AndroidFindBy(accessibility = "input-password")
    private WebElement passwordInput;

    @AndroidFindBy(accessibility = "login-button")
    private WebElement loginButton;

    @AndroidFindBy(accessibility = "button-LOGIN VALID USER")
    private WebElement loginValidUserButton;

    @AndroidFindBy(accessibility = "button-LOGIN INVALID USER")
    private WebElement loginInvalidUserButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Login']")
    private WebElement loginScreenTitle;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'logged in')]")
    private WebElement loggedInMessage;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Invalid')]")
    private WebElement errorMessage;

    // ================================================================
    // ACTIONS
    // ================================================================

    public AndroidWdioLoginPage enterEmail(String email) {
        log.info("Entering email: {}", email);
        sendKeys(emailInput, email);
        return this;
    }

    public AndroidWdioLoginPage enterPassword(String password) {
        log.info("Entering password");
        sendKeys(passwordInput, password);
        return this;
    }

    public AndroidWdioLoginPage tapLoginButton() {
        log.info("Tapping Login button");
        click(loginButton);
        return this;
    }

    public AndroidWdioLoginPage tapLoginValidUser() {
        log.info("Tapping Login Valid User quick-fill button");
        click(loginValidUserButton);
        return this;
    }

    public AndroidWdioLoginPage tapLoginInvalidUser() {
        log.info("Tapping Login Invalid User quick-fill button");
        click(loginInvalidUserButton);
        return this;
    }

    public boolean isLoggedInMessageDisplayed() {
        return isDisplayed(loggedInMessage);
    }

    public boolean isErrorMessageDisplayed() {
        return isDisplayed(errorMessage);
    }

    public String getErrorMessageText() {
        return getText(errorMessage);
    }

    public AndroidWdioLoginPage login(String email, String password) {
        log.info("Performing login with email: {}", email);
        enterEmail(email);
        enterPassword(password);
        tapLoginButton();
        return this;
    }

    // ================================================================
    // PAGE VERIFICATION
    // ================================================================

    @Override
    public boolean isPageLoaded() {
        boolean loaded = isDisplayed(loginScreenTitle);
        log.info("WDIO Login page loaded: {}", loaded);
        return loaded;
    }
}
