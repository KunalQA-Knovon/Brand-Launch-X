package org.BrandlaunchX.pages.xPaths;

import org.openqa.selenium.By;

public class dashboardXpath {
    protected final By dashboard() {
        return By.xpath("//a[normalize-space()='Dashboard']");
    }

    protected final By totalTasksLocator() {
        return By.xpath("//h6[normalize-space()='Total Task(s)']/preceding-sibling::h2");
    }

    protected final By totalCompleteTaskLocator(){
        return By.xpath("//h6[normalize-space()='Completed Task(s)']/preceding-sibling::h2");
    }
}
