package com.qa.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

/**
 * AndroidTestRunner — Cucumber TestNG runner for Android tests.
 *
 * Features  : src/test/resources/features/android/
 * Glue      : hooks + Android step definitions
 * Reports   : Allure + ExtentReports (via cucumber adapter plugin)
 *
 * Run with:
 *   mvn test -Pandroid
 *   mvn test -Pandroid -Dcucumber.filter.tags="@smoke"
 */
@CucumberOptions(
        features = "src/test/resources/features/android",
        glue = {
            "com.qa.hooks",
            "com.qa.stepdefs.android"
        },
        tags = "@android",
        plugin = {
            "pretty",
            "html:target/cucumber-reports/android-report.html",
            "json:target/cucumber-reports/android-report.json",
            "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm",
            "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        },
        monochrome = true,
        publish = false
)
public class AndroidTestRunner extends AbstractTestNGCucumberTests {

    /**
     * Override to enable parallel scenario execution.
     * Set parallel = true + configure TestNG thread count in testng-parallel.xml.
     */
    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
