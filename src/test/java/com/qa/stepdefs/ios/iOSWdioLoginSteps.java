package com.qa.stepdefs.ios;

import com.qa.pages.ios.iOSWdioHomePage;
import com.qa.pages.ios.iOSWdioLoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

/**
 * Step definitions for iOS WDIO Demo App login scenarios.
 */
public class iOSWdioLoginSteps {

    private static final Logger log = LogManager.getLogger(iOSWdioLoginSteps.class);
    private iOSWdioHomePage homePage;
    private iOSWdioLoginPage loginPage;

    @Given("the WDIO Demo App is launched on iOS")
    public void theWdioDemoAppIsLaunchedOnIOS() {
        log.info("GIVEN: WDIO Demo App is launched on iOS");
        homePage = new iOSWdioHomePage();
        Assert.assertTrue(homePage.isPageLoaded(), "iOS WDIO Home page did not load");
    }

    @When("the iOS user navigates to the Login screen")
    public void iosUserNavigatesToLoginScreen() {
        log.info("WHEN: Navigating to iOS Login screen");
        homePage.tapLoginTab();
        loginPage = new iOSWdioLoginPage();
        Assert.assertTrue(loginPage.isPageLoaded(), "iOS Login page did not load");
    }

    @When("the iOS user logs in with email {string} and password {string}")
    public void iosUserLogsIn(String email, String password) {
        log.info("WHEN: iOS user logging in with: {}", email);
        loginPage.login(email, password);
    }

    @Then("the iOS user should be logged in successfully")
    public void iosUserShouldBeLoggedIn() {
        log.info("THEN: Verifying iOS login success");
        Assert.assertTrue(loginPage.isLoggedInMessageDisplayed(),
                "iOS logged-in confirmation message not displayed");
    }
}
