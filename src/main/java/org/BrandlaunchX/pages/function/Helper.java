package org.BrandlaunchX.pages.function;

import org.openqa.selenium.WebDriver;

public class Helper {
    WebDriver driver;

    public Helper(WebDriver driver){
        this.driver = driver;
    }

    public String getTitle(){
        return driver.getTitle();
    }

    public String getCurrentUrl(){
        return driver.getCurrentUrl();
    }

    public void dismissAlert(){
        driver.switchTo().alert().dismiss();
    }

    public void acceptAlert(){
        driver.switchTo().alert().accept();
    }
}
