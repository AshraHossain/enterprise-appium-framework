package com.qa.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

/**
 * iOSTestRunner — Cucumber TestNG runner for iOS tests.
 *
 * Run with:
 *   mvn test -Pios
 *   mvn test -Pios -Dcucumber.filter.tags="@smoke"
 */
@CucumberOptions(
        features = "src/test/resources/features/ios",
        glue = {
            "com.qa.hooks",
            "com.qa.stepdefs.ios"
        },
        tags = "@ios",
        plugin = {
            "pretty",
            "html:target/cucumber-reports/ios-report.html",
            "json:target/cucumber-reports/ios-report.json",
            "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm",
            "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        },
        monochrome = true,
        publish = false
)
public class iOSTestRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = false)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
