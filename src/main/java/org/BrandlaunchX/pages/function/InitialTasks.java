package org.BrandlaunchX.pages.function;

import org.BrandlaunchX.pages.xPaths.initialTasksXpath;
import org.BrandlaunchX.utils.waitUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class InitialTasks extends initialTasksXpath {

    private final WebDriver driver;
    private final waitUtils wait;

    public InitialTasks(WebDriver driver){
        this.driver = driver;
        this.wait = new waitUtils(driver);
    }

    public void clickOnProfilePage() throws InterruptedException{
       WebElement clickProfile = wait.waitForElementClickable(profilePage, 5);
       clickProfile.click();
       Thread.sleep(1000);
        Actions actions = new Actions(driver);
        actions.sendKeys(Keys.ESCAPE);
    }

    public String getSelectedValue() throws InterruptedException {
        return new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//a[contains(@class,'nav-link') and contains(@class,'active')]//span")
                ))
                .getText().trim();
    }

    public void select_tasks_Of_MarketPlace(String taskName) throws InterruptedException {
       WebElement task = wait.waitForElementVisibility(marketingTasks(taskName), 10);
       WebElement checkBoxStatus = wait.waitForElementVisibility(getCheckBoxStatus(taskName), 10);
       if(!checkBoxStatus.isSelected()){
           task.click();
       }
    }

    public void select_Launch_Localization() throws InterruptedException{
        wait.waitForElementVisibility(clickLaunchLocalization, 5).click();
    }

    public void select_Global_Positioning_and_Key_Message_Localisation() throws InterruptedException {
//        wait.waitForElementVisibility(clickLaunchLocalizationCSS, 5).click();
//        wait.waitForElementVisibility(clickLaunchLocalizationIdentify, 5).click();
//        wait.waitForElementVisibility(clickLaunchLocalizationGlobal, 5).click();
//        wait.waitForElementVisibility(clickLaunchLocalizationTRAINING, 5).click();
//        wait.waitForElementVisibility(clickLaunchLocalizationMATERIALS, 5).click();
//        wait.waitForElementVisibility(clickLaunchLocalizationCRM, 5).click();
    }

    public void select_Market_Access() throws InterruptedException {
        wait.waitForElementVisibility(clickMarketAccess, 5).click();
    }

    public void select_Market_Access_tasks(String taskName) {
        WebElement checkbox = wait.waitForElementPresence(taskCheckboxByName(taskName), 5);
        WebElement label = wait.waitForElementClickable(taskLabelByName(taskName), 5);
        if (!checkbox.isSelected()) {
            label.click();
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeSelected(checkbox));
        }
    }

    public void selectMarketAccessSVD() throws InterruptedException {
        WebElement label = wait.waitForElementVisibility(marketAccessLabelByText, 5);
        label.click();
    }


    public void Select_clickMarketAS() throws InterruptedException {
        wait.waitForElementVisibility(clickMarketAS, 5).click();
    }

    public void select_clickMarketAD() throws InterruptedException {
        wait.waitForElementVisibility(clickMarketAD, 5).click();
    }

    public void select_clickMarketPricing() throws InterruptedException {
        wait.waitForElementVisibility(clickMarketPricing, 5).click();
    }

    public void select_Regulatory_Team() throws InterruptedException {
            wait.waitForElementVisibility(clickRegulatoryTeam, 5).click();
    }

    public void select_Regulatory_Tasks(String Task) throws InterruptedException {
       WebElement taskList = wait.waitForElementVisibility(RegulatoryTeamTasks(Task), 10);
       taskList.click();
    }

    public void select_Medical_Affairs() throws InterruptedException{
        wait.waitForElementVisibility(clickMedicalAffairs, 5).click();
    }

    public void selectMedicalAffairsTasks(String task) throws InterruptedException {
       wait.waitForElementVisibility(clickMedicalAffairTasks(task), 5).click();
    }

    public void select_Patient_Strategy() throws InterruptedException {
        wait.waitForElementVisibility(clickPatientStrategy, 5).click();
    }

    public void selectPatientStrategyTasks(String task) throws InterruptedException {
        wait.waitForElementVisibility(clickPatientStrategyTasks(task), 5).click();
    }

    public void select_Forecasting() throws InterruptedException{
        wait.waitForElementVisibility(clickForecasting, 5).click();
    }

    public void selectForCastingTasks(String task) throws InterruptedException {
        wait.waitForElementVisibility(clickForCastingTasks(task), 5).click();
    }

    public void select_Commercial_Effectiveness() throws InterruptedException{
        wait.waitForElementVisibility(clickCommercialEffectiveness, 5).click();
    }

    public void select_HR_Admin() throws InterruptedException{
        wait.waitForElementVisibility(clickHRAdmin, 5).click();
    }

    public void select_TechOps() throws InterruptedException{
        wait.waitForElementVisibility(clickTechOps, 5).click();
    }

    public void select_Finance() throws InterruptedException {
        wait.waitForElementVisibility(clickFinance, 5).click();
    }

    public void select_Manufacturing() throws InterruptedException {
        wait.waitForElementVisibility(clickManufacturing, 5).click();
    }

    public void selectNicheTab() throws InterruptedException{
        wait.waitForElementVisibility(selectNiche, 5).click();
    }

    public void selectProduct() throws InterruptedException{
        wait.waitForElementVisibility(selectProductPreparation, 5).click();
    }

    public void selectInternal() throws InterruptedException{
        wait.waitForElementVisibility(selectInternalPreparation, 5).click();
    }

    public void selectExternal() throws InterruptedException{
        wait.waitForElementVisibility(selectExternalPreparation, 5).click();
    }

    public void clickOnLaunchPlanButton() throws InterruptedException{
        wait.waitForElementVisibility(clickLaunchPlanButton, 5).click();
    }

    public List<String> getCheckBoxId(){
       List<WebElement> countId = driver.findElements(marketPlaceCheckboxes);
        List<String> list = new ArrayList<>();
       for(WebElement totalCheckBoxId : countId){
           if(totalCheckBoxId.isSelected()){
               String id = totalCheckBoxId.getAttribute("id");
               if(id!=null){
                   String getId = id.substring(id.lastIndexOf("CB"));
                   list.add(getId.toLowerCase());
               }
           }
       }

        return list.stream().sorted(Comparator.comparingInt(id ->
                Integer.parseInt(id.substring(2)))).toList();
    }

}
