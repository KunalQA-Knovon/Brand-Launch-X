package org.BrandlaunchX.pages.function;

import org.BrandlaunchX.utils.waitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {
    WebDriver driver;
    private final waitUtils wait;
    private final By usernameField = By.id("exampleInputEmail1");
    private final By passwordField = By.id("exampleInputPassword1");
    private final By loginButton = By.xpath("//button[normalize-space()='Submit']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new waitUtils(driver);
    }

    public void enterUsername(String userName) throws InterruptedException {
        WebElement element = wait.waitForElementVisibility(usernameField, 5);
        element.clear();
        element.sendKeys(userName);
    }

    public void enterPassword(String password) throws InterruptedException {
        WebElement element = wait.waitForElementVisibility(passwordField,5);
        element.clear();
        element.sendKeys(password);
    }

    public void clickOnLoginButton() {
        wait.waitForElementClickable(loginButton,5).click();
    }

}