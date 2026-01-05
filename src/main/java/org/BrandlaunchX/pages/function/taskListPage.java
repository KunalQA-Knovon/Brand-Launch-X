package org.BrandlaunchX.pages.function;

import io.cucumber.java.sl.In;
import io.cucumber.java.zh_cn.但是;
import org.BrandlaunchX.base.DriverManager;
import org.BrandlaunchX.pages.xPaths.listXpath;
import org.BrandlaunchX.utils.waitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class taskListPage extends listXpath {
    protected WebDriver driver;
    protected waitUtils wait ;

    public taskListPage(WebDriver driver){
        this.driver = driver;
        this.wait = new waitUtils(driver);
    }

    public void selectTaskList(List<String> data) throws InterruptedException {
        for (String taskId : data) {
            WebElement tasks = wait.waitForElementVisibility(taskList(taskId), 5);
            tasks.click();
        }
    }

    public Map<String, Integer> getSectionWiseTaskCount() {
        String[] taskSection = {
                "Marketing", "Launch Localisation", "Market Access",
                "Regulatory Team", "Medical Affairs", "Patient Strategy", "Forecasting",
                "Commercial Effectiveness", "HR & Admin", "Tech Ops", "Finance", "Manufacturing"
        };

        Map<String, Integer> map = new HashMap<>();

        for (int i = 0; i < taskSection.length; i++) {
            int selectCount = 0;
            By locator = getTaskId(taskSection[i], i + 1);
            if (locator == null) {
                System.err.println("Locator for section " + taskSection[i] + " is null");
                map.put(taskSection[i], 0);
                continue;
            }
            List<WebElement> checkboxes = driver.findElements(locator);
            for (WebElement cb : checkboxes) {
                if (cb != null && cb.isSelected()) {
                    String id = cb.getAttribute("id");
                    if (id != null && !id.isEmpty()) {
                        selectCount++;
                    }
                }
            }
            map.put(taskSection[i], selectCount);
        }
        return map;
    }

}
