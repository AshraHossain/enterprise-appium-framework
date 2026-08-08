package com.qa.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

/**
 * ParallelTestRunner — runs scenarios in parallel across multiple devices.
 *
 * Works with testng-parallel.xml which defines thread-count.
 * Each thread gets its own AppiumDriver via ThreadLocal in DriverFactory.
 * Device assignment is done by setDeviceIndex() based on thread position.
 *
 * Run with:
 *   mvn test -Pparallel
 */
@CucumberOptions(
        features = {
            "src/test/resources/features/android",
            "src/test/resources/features/ios"
        },
        glue = {
            "com.qa.hooks",
            "com.qa.stepdefs.android",
            "com.qa.stepdefs.ios"
        },
        plugin = {
            "pretty",
            "html:target/cucumber-reports/parallel-report.html",
            "json:target/cucumber-reports/parallel-report.json",
            "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm",
            "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        },
        monochrome = true,
        publish = false
)
public class ParallelTestRunner extends AbstractTestNGCucumberTests {

    /**
     * parallel = true distributes scenarios across threads.
     * Thread count is controlled by testng-parallel.xml.
     */
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
