package org.BrandlaunchX.base;

import org.BrandlaunchX.utils.ConfigLoaderUtils;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class BaseTest {

    protected static WebDriver driver;
    protected static final ConfigLoaderUtils configLoader = ConfigLoaderUtils.get();

    public static void setupDriver(){
        String browser = configLoader.getValue("browser");
        boolean headless = Boolean.parseBoolean(configLoader.getValue("headless"));
        long pageLoadTimeOut = Long.parseLong(configLoader.getValue("pageLoadTimeOut"));
        DriverManager.initializeDriver(browser, headless, pageLoadTimeOut);
        driver = DriverManager.getDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }

    public static void quitDriver(){
        if (driver != null) {
        DriverManager.quitDriver();
        }
    }

}