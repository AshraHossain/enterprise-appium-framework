package com.qa.stepdefs.android;

import com.qa.pages.android.AndroidSettingsPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

/**
 * Step definitions for Android Settings App scenarios.
 */
public class AndroidSettingsSteps {

    private static final Logger log = LogManager.getLogger(AndroidSettingsSteps.class);
    private AndroidSettingsPage settingsPage;

    @Given("the Android Settings app is launched")
    public void theAndroidSettingsAppIsLaunched() {
        log.info("GIVEN: Android Settings App is launched");
        settingsPage = new AndroidSettingsPage();
        Assert.assertTrue(settingsPage.isPageLoaded(), "Settings app did not load");
    }

    @When("the user navigates to Network and Internet settings")
    public void navigateToNetworkSettings() {
        log.info("WHEN: Navigating to Network and Internet");
        settingsPage.tapNetworkAndInternet();
    }

    @When("the user navigates to Apps settings")
    public void navigateToAppsSettings() {
        log.info("WHEN: Navigating to Apps");
        settingsPage.tapApps();
    }

    @Then("the Settings home screen should be displayed")
    public void settingsHomeScreenShouldBeDisplayed() {
        log.info("THEN: Verifying Settings home screen");
        Assert.assertTrue(settingsPage.isSettingsTitleDisplayed(),
                "Settings title not visible on home screen");
    }
}
