package com.qa.stepdefs.android;

import com.qa.pages.android.AndroidWdioHomePage;
import com.qa.pages.android.AndroidWdioLoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

/**
 * Step definitions for Android WDIO Demo App login scenarios.
 */
public class AndroidWdioLoginSteps {

    private static final Logger log = LogManager.getLogger(AndroidWdioLoginSteps.class);

    private AndroidWdioHomePage homePage;
    private AndroidWdioLoginPage loginPage;

    // ================================================================
    // GIVEN
    // ================================================================

    @Given("the WDIO Demo App is launched on Android")
    public void theWdioDemoAppIsLaunchedOnAndroid() {
        log.info("GIVEN: WDIO Demo App is launched (driver already initialized by Hooks)");
        homePage = new AndroidWdioHomePage();
        Assert.assertTrue(homePage.isPageLoaded(), "WDIO Home page did not load");
    }

    // ================================================================
    // WHEN
    // ================================================================

    @When("the user navigates to the Login screen")
    public void theUserNavigatesToLoginScreen() {
        log.info("WHEN: Navigating to Login screen");
        homePage.tapLoginTab();
        loginPage = new AndroidWdioLoginPage();
        Assert.assertTrue(loginPage.isPageLoaded(), "Login page did not load");
    }

    @When("the user enters email {string} and password {string}")
    public void theUserEntersCredentials(String email, String password) {
        log.info("WHEN: Entering credentials — email: {}", email);
        loginPage.enterEmail(email).enterPassword(password);
    }

    @When("the user taps the Login button")
    public void theUserTapsLoginButton() {
        log.info("WHEN: Tapping Login button");
        loginPage.tapLoginButton();
    }

    @When("the user taps the Login Valid User button")
    public void theUserTapsLoginValidUserButton() {
        log.info("WHEN: Tapping Login Valid User shortcut");
        loginPage.tapLoginValidUser().tapLoginButton();
    }

    @When("the user taps the Login Invalid User button")
    public void theUserTapsLoginInvalidUserButton() {
        log.info("WHEN: Tapping Login Invalid User shortcut");
        loginPage.tapLoginInvalidUser().tapLoginButton();
    }

    // ================================================================
    // THEN
    // ================================================================

    @Then("the user should be logged in successfully")
    public void theUserShouldBeLoggedInSuccessfully() {
        log.info("THEN: Verifying successful login");
        Assert.assertTrue(loginPage.isLoggedInMessageDisplayed(),
                "Expected logged-in confirmation message to be displayed");
    }

    @Then("the user should see a login error message")
    public void theUserShouldSeeLoginErrorMessage() {
        log.info("THEN: Verifying error message is displayed");
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(),
                "Expected login error message to be displayed");
    }

    @And("the error message should contain {string}")
    public void theErrorMessageShouldContain(String expectedText) {
        String actual = loginPage.getErrorMessageText();
        log.info("AND: Error message text = '{}'", actual);
        Assert.assertTrue(actual.contains(expectedText),
                "Expected error to contain: '" + expectedText + "' but got: '" + actual + "'");
    }
}
