package com.qa.core.utils;

import com.qa.config.ConfigManager;
import com.qa.core.factory.DriverFactory;
import io.qameta.allure.Allure;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * ScreenshotUtils — captures screenshots and attaches them to Allure/ExtentReports.
 */
public class ScreenshotUtils {

    private static final Logger log = LogManager.getLogger(ScreenshotUtils.class);
    private static final String SCREENSHOT_DIR = ConfigManager.getConfig().screenshotDir();

    private ScreenshotUtils() {}

    /**
     * Takes a screenshot and saves it to disk.
     *
     * @param testName used as filename prefix
     * @return absolute path to the saved screenshot
     */
    public static String captureScreenshot(String testName) {
        try {
            byte[] screenshotBytes = ((TakesScreenshot) DriverFactory.getDriver())
                    .getScreenshotAs(OutputType.BYTES);

            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String fileName = testName + "_" + timestamp + ".png";
            String filePath = SCREENSHOT_DIR + File.separator + fileName;

            File destFile = new File(filePath);
            FileUtils.forceMkdirParent(destFile);
            FileUtils.writeByteArrayToFile(destFile, screenshotBytes);

            log.info("Screenshot saved: {}", filePath);
            return filePath;
        } catch (IOException e) {
            log.error("Failed to save screenshot", e);
            return null;
        }
    }

    /**
     * Captures screenshot and attaches it directly to Allure report.
     *
     * @param screenshotName label shown in Allure
     */
    public static void attachScreenshotToAllure(String screenshotName) {
        try {
            byte[] screenshot = ((TakesScreenshot) DriverFactory.getDriver())
                    .getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment(screenshotName, "image/png", new ByteArrayInputStream(screenshot), ".png");
            log.info("Screenshot attached to Allure: {}", screenshotName);
        } catch (Exception e) {
            log.error("Failed to attach screenshot to Allure", e);
        }
    }

    /**
     * Returns screenshot as byte array — used by ExtentReports Base64 embedding.
     */
    public static byte[] captureScreenshotAsBytes() {
        try {
            return ((TakesScreenshot) DriverFactory.getDriver())
                    .getScreenshotAs(OutputType.BYTES);
        } catch (Exception e) {
            log.error("Failed to capture screenshot bytes", e);
            return new byte[0];
        }
    }
}
