package com.qa.pages;

import com.qa.core.factory.DriverFactory;
import com.qa.core.utils.GestureUtils;
import com.qa.core.utils.WaitUtils;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.time.Duration;

/**
 * BasePage — parent for all Page Objects.
 * Initializes PageFactory with AppiumFieldDecorator (supports @AndroidFindBy / @iOSXCUITFindBy).
 * Provides common mobile interaction wrappers used across all pages.
 */
public abstract class BasePage {

    protected final Logger log = LogManager.getLogger(this.getClass());

    protected BasePage() {
        PageFactory.initElements(
            new AppiumFieldDecorator(getDriver(), Duration.ofSeconds(10)),
            this
        );
    }

    protected AppiumDriver getDriver() {
        return DriverFactory.getDriver();
    }

    // ================================================================
    // COMMON INTERACTIONS
    // ================================================================

    protected void click(WebElement element) {
        WaitUtils.waitForClickability(element).click();
        log.debug("Clicked element: {}", element);
    }

    protected void sendKeys(WebElement element, String text) {
        WaitUtils.waitForVisibility(element);
        element.clear();
        element.sendKeys(text);
        log.debug("Typed '{}' into element", text);
    }

    protected String getText(WebElement element) {
        return WaitUtils.waitForVisibility(element).getText();
    }

    protected boolean isDisplayed(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    protected void swipeUp() {
        GestureUtils.swipe(GestureUtils.Direction.UP);
    }

    protected void swipeDown() {
        GestureUtils.swipe(GestureUtils.Direction.DOWN);
    }

    protected void swipeLeft() {
        GestureUtils.swipe(GestureUtils.Direction.LEFT);
    }

    protected void swipeRight() {
        GestureUtils.swipe(GestureUtils.Direction.RIGHT);
    }

    // ================================================================
    // PAGE VERIFICATION
    // ================================================================

    /**
     * Each page must implement this to verify it has loaded correctly.
     */
    public abstract boolean isPageLoaded();
}
