package org.BrandlaunchX.pages.function;

import org.BrandlaunchX.pages.xPaths.worldMapDataPageXpath;
import org.BrandlaunchX.utils.waitUtils;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class WorldMapDataPage extends worldMapDataPageXpath {

    private final WebDriver driver;
    private final waitUtils wait;

    public WorldMapDataPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new waitUtils(driver);
    }

    public void chooseCountry(String countryName) throws InterruptedException{
        WebElement dropdown = wait.waitForElementVisibility(countryDropdown,5);
        new Select(dropdown).selectByVisibleText(countryName);
    }

    public void enterSequenceNumber(int number) throws InterruptedException {
        WebElement element = wait.waitForElementVisibility(sequenceNumber,5);
        element.clear();
        element.sendKeys(String.valueOf(number));

        for(int i=0; i<2; i++){
            Thread.sleep(500);
            element.sendKeys(Keys.ARROW_UP);
        }

        for(int i=0; i<2; i++){
            Thread.sleep(500);
            element.sendKeys(Keys.ARROW_DOWN);
        }
    }

    public void clickOnAddButton(){
        wait.waitForElementClickable(addButton, 5);
    }

    public void chooseDate(String month, String year, String day) throws InterruptedException {
       wait.waitForElementVisibility(dateCalender,5).click();

        WebElement monthElement = wait.waitForElementVisibility(monthDropdown, 5);
        new Select(monthElement).selectByVisibleText(month);

        WebElement yearElement = wait.waitForElementVisibility(yearDropdown,5);
        new Select(yearElement).selectByVisibleText(year);

        List<WebElement> days = wait.waitForElementsVisibility(daysXpath, 5);
        for (WebElement d : days) {
            if (d.getText().equals(day)) {
                d.click();
                break;
            }
        }
    }

    public void enterGivenDate(String date) throws InterruptedException {
      WebElement dateField = wait.waitForElementVisibility(dateCalender,5);
      dateField.clear();
      dateField.sendKeys(date);
      dateField.sendKeys(Keys.ENTER);
    }

    public void launchBudget(int budget) throws  InterruptedException{
       WebElement launchBudgetElement = wait.waitForElementVisibility(enterBudget, 5);
       launchBudgetElement.clear();
       launchBudgetElement.sendKeys(String.valueOf(budget));

       for(int i=0; i<2; i++){
           Thread.sleep(500);
           launchBudgetElement.sendKeys(Keys.ARROW_UP);
       }
       for(int i=0; i<2; i++){
           Thread.sleep(500);
           launchBudgetElement.sendKeys(Keys.ARROW_DOWN);
       }
    }

    public void chooseCurrency(String currency) throws  InterruptedException{
        WebElement budgetCurrency = wait.waitForElementVisibility(selectBudgetCurrency, 5);
        new Select(budgetCurrency).selectByVisibleText(currency);
    }

    public String getLaunchBudgetCurrency() throws InterruptedException {
        WebElement budgetCurrency = wait.waitForElementVisibility(selectBudgetCurrency, 5);
        return new Select(budgetCurrency).getFirstSelectedOption().getAttribute("value");
    }

    public void setEnter1stYearRevenueForecast(int Amount) throws InterruptedException {
        WebElement enter = wait.waitForElementVisibility(enter1stYearRevenue, 5);
        enter.clear();
        enter.sendKeys(String.valueOf(Amount));

        for(int i=0; i<4; i++){
            Thread.sleep(500);
            enter.sendKeys(Keys.ARROW_UP);
        }
        for(int i=0; i<4; i++){
            Thread.sleep(500);
            enter.sendKeys(Keys.ARROW_DOWN);
        }
    }

    public String get1stYearRevenueForecastCurrency() throws InterruptedException {
        WebElement YearRevenueForecastCurrency = wait.waitForElementVisibility(YearRevenueCurrency, 5);
        return new Select(YearRevenueForecastCurrency).getFirstSelectedOption().getAttribute("value");
    }



    public void clickOnNextButton() throws  InterruptedException{
        wait.waitForElementVisibility(clickNext, 5).click();

    }

}
