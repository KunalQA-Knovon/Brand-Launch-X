package org.BrandlaunchX.pages.xPaths;

import org.openqa.selenium.By;

public class initialTasksXpath {

    protected final By profilePage = By.xpath("//i[@class='far fa-file']");
    protected final By profileOutsidePage = By.xpath("//div[@id='exampleModal-large']");
    protected final By sideMenu = By.xpath("//a[contains(@class,'nav-link') and contains(@class,'active')]//span");

    /* Market Place xPaths */
    protected final By clickMarketPlace = By.xpath("//span[normalize-space()='Marketing']");

    protected final By marketingTasks(String taskName){
        return By.xpath("//span[normalize-space()='"+taskName+"']");
    }

    protected final By getCheckBoxStatus(String taskName){
        return By.xpath(
                "//span[normalize-space()='" + taskName + "']/preceding-sibling::div//input[@type='checkbox']"
        );
    }


    /* Launch Localization */
    protected final By clickLaunchLocalization = By.xpath("//span[normalize-space()='Launch Localisation']");
    protected final By clickLaunchLocalizationCSS(){
        return By.xpath("//span[normalize-space()='CSS: Localise GMA Core Scientific Statement (CSS) and materials']");
    }

    /* Market Access */
    protected final By clickMarketAccess = By.xpath("//span[normalize-space()='Market Access']");

    protected By taskCheckboxByName(String taskName) {
        return By.xpath("//span[contains(text(),'" + taskName + "')]/preceding-sibling::div//input[@type='checkbox']");
    }

    protected By taskLabelByName(String taskName) {
        return By.xpath("//span[contains(text(),'" + taskName + "')]/ancestor::label");
    }

    protected By marketAccessLabelByText =
            By.xpath("//span[normalize-space()='Market Access: Strategy, Value Dossier and Pricing']/ancestor::label");

    protected final By clickMarketAS = By.xpath("//span[normalize-space()='Market Access Strategy']/ancestor::label");
    protected final By clickMarketAD = By.xpath("//span[normalize-space()='Value Dossier, Evidence Generation  & Value Communication']/ancestor::label");
    protected final By clickMarketPricing = By.xpath("//span[normalize-space()='Pricing']/ancestor::label");

    /* Regulatory Team */
    protected final By clickRegulatoryTeam = By.xpath("//span[normalize-space()='Regulatory Team']");

    protected By RegulatoryTeamTasks(String Task){
        return By.xpath("//span[contains(@class,'ng-scope')]//span[contains(@class,'select-none text-xl ng-binding')][normalize-space()='"+Task+"']");
    }


    protected final By clickMedicalAffairs = By.xpath("//span[normalize-space()='Medical Affairs']");
    protected final By clickMedicalAffairTasks(String Task){
        return By.xpath("//span[contains(@class,'ng-scope')]//span[contains(@class,'select-none text-xl ng-binding')][normalize-space()='"+Task+"']");
    }
    protected final By clickPatientStrategy = By.xpath("//span[normalize-space()='Patient Strategy']");

    public final By clickPatientStrategyTasks(String tasks){
        return By.xpath("//span[contains(@class,'ng-scope')]//span[contains(@class,'select-none text-xl ng-binding')][normalize-space()='"+tasks+"']");
    }
    protected final By clickForecasting = By.xpath("//span[contains(@class,'text-xl text-black inline ng-binding')][normalize-space()='Forecasting']");

    protected final By clickForCastingTasks (String task){
        return By.xpath("//span[contains(@class,'ng-scope')]//span[contains(@class,'select-none text-xl ng-binding')][normalize-space()='"+task+"']");
    }
    protected final By clickCommercialEffectiveness = By.xpath("//span[normalize-space()='Commerical Effectiveness']");
    protected final By clickHRAdmin = By.xpath("//span[normalize-space()='HR & Admin']");
    protected final By clickTechOps = By.xpath("//span[contains(@class,'text-xl text-black inline ng-binding')][normalize-space()='Tech Ops']");
    protected final By clickFinance = By.xpath("//span[normalize-space()='Finance']");
    protected final By clickManufacturing = By.xpath("//span[normalize-space()='Manufacturing']");

    protected By selectNiche = By.xpath("//a[@id='globalSection-tab']");
    protected By selectProductPreparation = By.xpath("//span[contains(@class,'text-xl text-black d-inline-block my-auto')]");
    protected By selectInternalPreparation = By.xpath("//span[contains(@class,'text-black d-inline-block my-auto')][contains(text(),'Internal')]");
    protected By selectExternalPreparation = By.xpath("//span[contains(@class,'text-black d-inline-block my-auto')][contains(text(),'External')]");


    protected final By marketPlaceCheckboxes = By.xpath("//input[starts-with(@id,'initialTaskCB')]");
    protected By clickLaunchPlanButton = By.xpath("//button[normalize-space()='Create Launch Plan']");

}
