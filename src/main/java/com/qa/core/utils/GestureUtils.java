package com.qa.core.utils;

import com.qa.core.factory.DriverFactory;
import io.appium.java_client.AppiumDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Arrays;

/**
 * GestureUtils — W3C Actions API-based mobile gestures.
 * Supports swipe, scroll, tap, long press — compatible with Appium 9.x.
 */
public class GestureUtils {

    private static final Logger log = LogManager.getLogger(GestureUtils.class);

    public enum Direction { UP, DOWN, LEFT, RIGHT }

    private GestureUtils() {}

    private static AppiumDriver driver() {
        return DriverFactory.getDriver();
    }

    // ================================================================
    // TAP
    // ================================================================

    public static void tap(WebElement element) {
        Point location = element.getLocation();
        Dimension size = element.getSize();
        int x = location.getX() + size.getWidth() / 2;
        int y = location.getY() + size.getHeight() / 2;
        tapAt(x, y);
    }

    public static void tapAt(int x, int y) {
        log.debug("Tapping at coordinates ({}, {})", x, y);
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence tap = new Sequence(finger, 1);
        tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y));
        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver().perform(Arrays.asList(tap));
    }

    // ================================================================
    // LONG PRESS
    // ================================================================

    public static void longPress(WebElement element, int durationMillis) {
        Point location = element.getLocation();
        Dimension size = element.getSize();
        int x = location.getX() + size.getWidth() / 2;
        int y = location.getY() + size.getHeight() / 2;
        log.debug("Long pressing at ({}, {}) for {}ms", x, y, durationMillis);
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence longPress = new Sequence(finger, 1);
        longPress.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y));
        longPress.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        longPress.addAction(finger.createPointerMove(Duration.ofMillis(durationMillis), PointerInput.Origin.viewport(), x, y));
        longPress.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver().perform(Arrays.asList(longPress));
    }

    // ================================================================
    // SWIPE
    // ================================================================

    public static void swipe(Direction direction) {
        Dimension screenSize = driver().manage().window().getSize();
        int width = screenSize.getWidth();
        int height = screenSize.getHeight();
        int centerX = width / 2;
        int centerY = height / 2;

        int startX, startY, endX, endY;

        switch (direction) {
            case UP -> {
                startX = centerX; startY = (int)(height * 0.75);
                endX = centerX;   endY = (int)(height * 0.25);
            }
            case DOWN -> {
                startX = centerX; startY = (int)(height * 0.25);
                endX = centerX;   endY = (int)(height * 0.75);
            }
            case LEFT -> {
                startX = (int)(width * 0.75); startY = centerY;
                endX = (int)(width * 0.25);   endY = centerY;
            }
            case RIGHT -> {
                startX = (int)(width * 0.25); startY = centerY;
                endX = (int)(width * 0.75);   endY = centerY;
            }
            default -> throw new IllegalArgumentException("Unknown direction: " + direction);
        }

        performSwipe(startX, startY, endX, endY, 600);
        log.debug("Swiped {}", direction);
    }

    public static void swipeOnElement(WebElement element, Direction direction) {
        Point location = element.getLocation();
        Dimension size = element.getSize();
        int startX, startY, endX, endY;

        switch (direction) {
            case UP -> {
                startX = location.getX() + size.getWidth() / 2;
                startY = location.getY() + (int)(size.getHeight() * 0.8);
                endX = startX;
                endY = location.getY() + (int)(size.getHeight() * 0.2);
            }
            case DOWN -> {
                startX = location.getX() + size.getWidth() / 2;
                startY = location.getY() + (int)(size.getHeight() * 0.2);
                endX = startX;
                endY = location.getY() + (int)(size.getHeight() * 0.8);
            }
            default -> throw new IllegalArgumentException("Element swipe supports UP/DOWN only");
        }

        performSwipe(startX, startY, endX, endY, 600);
    }

    private static void performSwipe(int startX, int startY, int endX, int endY, int durationMs) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(durationMs), PointerInput.Origin.viewport(), endX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver().perform(Arrays.asList(swipe));
    }

    // ================================================================
    // SCROLL TO ELEMENT
    // ================================================================

    public static void scrollToElement(WebElement element) {
        int maxScrolls = 10;
        int scrollCount = 0;
        while (scrollCount < maxScrolls) {
            try {
                if (element.isDisplayed()) {
                    log.debug("Element found after {} scrolls", scrollCount);
                    return;
                }
            } catch (Exception ignored) {}
            swipe(Direction.UP);
            scrollCount++;
        }
        log.warn("Element may not be visible after {} scroll attempts", maxScrolls);
    }
}
