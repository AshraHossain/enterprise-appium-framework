package com.qa.core.utils;

import com.qa.config.ConfigManager;
import com.qa.core.factory.DriverFactory;
import io.appium.java_client.AppiumDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * WaitUtils — centralized explicit and fluent wait methods.
 * All waits use the current thread's driver from DriverFactory (ThreadLocal-safe).
 */
public class WaitUtils {

    private static final Logger log = LogManager.getLogger(WaitUtils.class);
    private static final int DEFAULT_WAIT = ConfigManager.getConfig().explicitWait();

    private WaitUtils() {}

    private static WebDriverWait getWait() {
        return getWait(DEFAULT_WAIT);
    }

    private static WebDriverWait getWait(int seconds) {
        return new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(seconds));
    }

    private static FluentWait<AppiumDriver> getFluentWait(int timeoutSeconds, int pollMillis) {
        return new FluentWait<>(DriverFactory.getDriver())
                .withTimeout(Duration.ofSeconds(timeoutSeconds))
                .pollingEvery(Duration.ofMillis(pollMillis))
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class);
    }

    // ================================================================
    // VISIBILITY WAITS
    // ================================================================

    public static WebElement waitForVisibility(WebElement element) {
        log.debug("Waiting for element visibility");
        return getWait().until(ExpectedConditions.visibilityOf(element));
    }

    public static WebElement waitForVisibility(WebElement element, int seconds) {
        return getWait(seconds).until(ExpectedConditions.visibilityOf(element));
    }

    public static WebElement waitForVisibility(By locator) {
        return getWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // ================================================================
    // CLICKABILITY WAITS
    // ================================================================

    public static WebElement waitForClickability(WebElement element) {
        log.debug("Waiting for element to be clickable");
        return getWait().until(ExpectedConditions.elementToBeClickable(element));
    }

    public static WebElement waitForClickability(By locator) {
        return getWait().until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static WebElement waitForClickability(WebElement element, int seconds) {
        return getWait(seconds).until(ExpectedConditions.elementToBeClickable(element));
    }

    // ================================================================
    // PRESENCE WAITS
    // ================================================================

    public static WebElement waitForPresence(By locator) {
        return getWait().until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    // ================================================================
    // INVISIBILITY WAITS
    // ================================================================

    public static boolean waitForInvisibility(WebElement element) {
        return getWait().until(ExpectedConditions.invisibilityOf(element));
    }

    public static boolean waitForInvisibility(By locator) {
        return getWait().until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    // ================================================================
    // TEXT WAITS
    // ================================================================

    public static boolean waitForTextToBe(WebElement element, String text) {
        return getWait().until(ExpectedConditions.textToBePresentInElement(element, text));
    }

    public static boolean waitForTextContains(By locator, String text) {
        return getWait().until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
    }

    // ================================================================
    // FLUENT WAIT
    // ================================================================

    public static WebElement fluentWait(By locator, int timeoutSeconds, int pollMillis) {
        return getFluentWait(timeoutSeconds, pollMillis)
                .until(driver -> driver.findElement(locator));
    }

    // ================================================================
    // STATIC SLEEP (use sparingly!)
    // ================================================================

    public static void hardWait(int milliseconds) {
        log.warn("Using hardWait({}ms) — consider replacing with explicit wait", milliseconds);
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
