package com.qa.core.listeners;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.qa.config.ConfigManager;
import com.qa.core.factory.DriverFactory;
import com.qa.core.utils.ScreenshotUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.util.Base64;

/**
 * TestNGListener — plugs into TestNG lifecycle to:
 * - Create ExtentTest entries per test method
 * - Attach screenshots on failure
 * - Log pass/fail/skip statuses
 * - Flush the Extent report at the end of the suite
 */
public class TestNGListener implements ITestListener {

    private static final Logger log = LogManager.getLogger(TestNGListener.class);

    @Override
    public void onStart(ITestContext context) {
        log.info("=== Test Suite Started: {} ===", context.getName());
        ExtentReportManager.getInstance(); // ensure initialized
    }

    @Override
    public void onTestStart(ITestResult result) {
        String testName = getTestName(result);
        log.info(">>> Test Started: {}", testName);

        ExtentTest test = ExtentReportManager.getInstance()
                .createTest(testName, result.getMethod().getDescription());
        test.assignCategory(ConfigManager.getConfig().platform().toUpperCase());
        ExtentReportManager.setTest(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        String testName = getTestName(result);
        log.info("<<< PASSED: {}", testName);
        ExtentReportManager.getTest().log(Status.PASS, "Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = getTestName(result);
        log.error("<<< FAILED: {} — {}", testName, result.getThrowable().getMessage());

        ExtentTest test = ExtentReportManager.getTest();
        test.log(Status.FAIL, result.getThrowable());

        // Attach screenshot to Extent report
        if (ConfigManager.getConfig().screenshotOnFailure() && DriverFactory.isDriverInitialized()) {
            try {
                byte[] screenshotBytes = ScreenshotUtils.captureScreenshotAsBytes();
                String base64Screenshot = Base64.getEncoder().encodeToString(screenshotBytes);
                test.addScreenCaptureFromBase64String(base64Screenshot, "Failure Screenshot");
                ScreenshotUtils.attachScreenshotToAllure("Failure: " + testName);
            } catch (Exception e) {
                log.warn("Could not attach screenshot: {}", e.getMessage());
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        String testName = getTestName(result);
        log.warn("--- SKIPPED: {}", testName);
        ExtentReportManager.getTest().log(Status.SKIP,
                result.getThrowable() != null ? result.getThrowable() : new Exception("Test Skipped"));
    }

    @Override
    public void onFinish(ITestContext context) {
        log.info("=== Test Suite Finished: {} ===", context.getName());
        log.info("PASSED: {} | FAILED: {} | SKIPPED: {}",
                context.getPassedTests().size(),
                context.getFailedTests().size(),
                context.getSkippedTests().size());
        ExtentReportManager.flushReports();
    }

    private String getTestName(ITestResult result) {
        return result.getTestClass().getRealClass().getSimpleName()
                + " - " + result.getMethod().getMethodName();
    }
}
