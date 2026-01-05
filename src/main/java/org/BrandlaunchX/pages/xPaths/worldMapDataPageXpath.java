package org.BrandlaunchX.pages.xPaths;

import org.openqa.selenium.By;

public class worldMapDataPageXpath {

    protected final By countryDropdown = By.id("idCountryList");
    protected final By sequenceNumber = By.id("countrySeq");
    protected final By addButton = By.xpath("//button[normalize-space()='Add']");
    protected final By dateCalender = By.xpath("//input[@placeholder='Launch Date']");
    protected final By monthDropdown = By.xpath("//select[@class='ui-datepicker-month']");
    protected final By yearDropdown = By.xpath("//select[@class='ui-datepicker-year']");
    protected final By daysXpath = By.xpath("//table[@class='ui-datepicker-calendar']//td[@data-handler='selectDay']/a");
    protected final By enterBudget = By.xpath("//input[@id='launchCurrencyAmountCS']");
    protected final By selectBudgetCurrency = By.id("launchBudgetCurrencyCS");
    protected final By enter1stYearRevenue = By.id("launchCurrencyAmountCS1");
    protected final By YearRevenueCurrency = By.xpath("//select[@id='launchBudgetCurrencyCS1']");
    protected final By clickNext = By.xpath("//button[normalize-space()='Next']");

}
