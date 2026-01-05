package org.BrandlaunchX.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.BrandlaunchX.base.BaseTest;
import org.BrandlaunchX.utils.ConfigLoaderUtils;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;


@CucumberOptions(
        features = "src/test/resources/features",
        glue = {
                "org.BrandlaunchX.hooks",
                "org.BrandlaunchX.stepDefinitions"
        },
        tags = "not @Skip",
        dryRun = false,

        monochrome = true
)

public class TestRunner extends AbstractTestNGCucumberTests {

}
