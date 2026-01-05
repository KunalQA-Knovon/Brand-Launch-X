package org.BrandlaunchX.pages.function;

import org.BrandlaunchX.pages.xPaths.dashboardXpath;
import org.BrandlaunchX.utils.waitUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class dashBoardPage extends dashboardXpath {
    protected WebDriver driver;
    waitUtils wait;

    public dashBoardPage(WebDriver driver){
        this.driver = driver;
        this.wait = new waitUtils(driver);
    }

    public void selectDashboard() throws InterruptedException {
        wait.waitForElementVisibility(dashboard(), 5).click();
    }

    public void checkTotalTaskCount() throws InterruptedException {
       WebElement totalTaskCount = wait.waitForElementVisibility(totalTasksLocator(), 5);
      int totalCount = Integer.parseInt(totalTaskCount.getText());

        System.out.println("Total Task(s) : " + totalCount);
    }

}
