package org.BrandlaunchX.pages.xPaths;

import org.openqa.selenium.By;

public class listXpath {

    protected By taskList(String id) {
        return By.xpath("//div[@id='"+id+"']");
    }
    protected By getTaskId (String name, int num){
        return By.xpath("//a[.//span[normalize-space()='"+name+"']]" +
                "/following::ul[contains(@class,'nav-list')]["+num+"]" +
                "//input[@type='checkbox']");
    }

}
