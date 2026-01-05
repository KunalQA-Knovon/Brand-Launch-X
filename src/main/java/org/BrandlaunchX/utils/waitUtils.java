package org.BrandlaunchX.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class waitUtils {
    WebDriver driver;

    public waitUtils(WebDriver driver){
        this.driver = driver;
    }

    public WebElement waitForElementVisibility(By Locator, int Timeout) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(Timeout));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(Locator));
    }

    public List<WebElement> waitForElementsVisibility(By Locator, int Timeout) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(Timeout));
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(Locator));
    }



    public WebElement waitForElementClickable(By Locator, int Timeout){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(Timeout));
        return wait.until(ExpectedConditions.elementToBeClickable(Locator));
    }

    public WebElement waitForElementPresence(By Locator, int Timeout){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(Timeout));
        return wait.until(ExpectedConditions.presenceOfElementLocated(Locator));
    }

}
