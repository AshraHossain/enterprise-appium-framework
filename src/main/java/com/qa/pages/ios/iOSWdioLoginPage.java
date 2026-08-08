package com.qa.pages.ios;

import com.qa.pages.BasePage;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;

/**
 * iOSWdioLoginPage — Page Object for WDIO Demo App Login screen (iOS).
 */
public class iOSWdioLoginPage extends BasePage {

    @iOSXCUITFindBy(accessibility = "input-email")
    private WebElement emailInput;

    @iOSXCUITFindBy(accessibility = "input-password")
    private WebElement passwordInput;

    @iOSXCUITFindBy(accessibility = "login-button")
    private WebElement loginButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Login']")
    private WebElement loginTitle;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'logged in')]")
    private WebElement loggedInMessage;

    // ================================================================
    // ACTIONS
    // ================================================================

    public iOSWdioLoginPage enterEmail(String email) {
        log.info("Entering email on iOS: {}", email);
        sendKeys(emailInput, email);
        return this;
    }

    public iOSWdioLoginPage enterPassword(String password) {
        log.info("Entering password on iOS");
        sendKeys(passwordInput, password);
        return this;
    }

    public iOSWdioLoginPage tapLoginButton() {
        log.info("Tapping Login button on iOS");
        click(loginButton);
        return this;
    }

    public iOSWdioLoginPage login(String email, String password) {
        return enterEmail(email).enterPassword(password).tapLoginButton();
    }

    public boolean isLoggedInMessageDisplayed() {
        return isDisplayed(loggedInMessage);
    }

    @Override
    public boolean isPageLoaded() {
        return isDisplayed(loginTitle);
    }
}
