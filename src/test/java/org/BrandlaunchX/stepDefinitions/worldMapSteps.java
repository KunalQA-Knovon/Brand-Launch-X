package org.BrandlaunchX.stepDefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import org.BrandlaunchX.base.DriverManager;
import org.BrandlaunchX.pages.function.*;
import org.BrandlaunchX.utils.ConfigLoaderUtils;
import org.BrandlaunchX.utils.SharedState;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;
import java.util.Map;

public class worldMapSteps{
    ConfigLoaderUtils configLoaderUtils = new ConfigLoaderUtils();
    WebDriver driver = DriverManager.getDriver();
    LoginPage loginPage = new LoginPage(driver);
    WorldMapDataPage worldMapDataPage = new WorldMapDataPage(driver);
    InitialTasks initialTasks = new InitialTasks(driver);
    Helper helper = new Helper(DriverManager.getDriver());
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    taskListPage taskListPage = new taskListPage(DriverManager.getDriver());
    dashBoardPage dashBoardPage = new dashBoardPage(DriverManager.getDriver());

    @Given("the user launches the browser")
    public void the_user_launches_the_browser() {
        driver.get(configLoaderUtils.getValue("baseUrl"));
    }
    @Given("the user opens the BrandLaunchX login page")
    public void the_user_opens_the_brand_launch_x_login_page() throws InterruptedException {

    }
    @When("the user logs in with valid admin credentials")
    public void the_user_logs_in_with_valid_admin_credentials() throws InterruptedException {
            loginPage.enterUsername(configLoaderUtils.getValue("username"));
            loginPage.enterPassword(configLoaderUtils.getValue("password"));
            loginPage.clickOnLoginButton();
    }
    @Then("the user should be redirected to the World Map page")
    public void the_user_should_be_redirected_to_the_world_map_page() {
    }
    @When("the user selects a country")
    public void the_user_selects_a_country() throws InterruptedException {
        worldMapDataPage.chooseCountry("India");
    }
    @When("the user provides a valid sequence number")
    public void the_user_provides_a_valid_sequence_number() throws InterruptedException {
        worldMapDataPage.enterSequenceNumber(10);
        worldMapDataPage.clickOnAddButton();
    }

    @Then("the country should be added to the world map successfully")
    public void the_country_should_be_added_to_the_world_map_successfully() {

    }

    @When("the user selects the expected launch date")
    public void the_user_selects_the_expected_launch_date() throws InterruptedException {
        worldMapDataPage.chooseDate("Jan", "2016", "10");
        worldMapDataPage.enterGivenDate("29-11-2005");

    }

    @When("the user enters the launch budget amount")
    public void the_user_enters_the_launch_budget_amount() throws InterruptedException {
        worldMapDataPage.launchBudget(300);
    }

    @When("the user selects the launch budget currency")
    public void the_user_selects_the_launch_budget_currency() throws InterruptedException {
        worldMapDataPage.chooseCurrency("INR");

    }

    @When("the user enters the first-year revenue forecast amount")
    public void the_user_enters_the_first_year_revenue_forecast_amount() throws InterruptedException {
        worldMapDataPage.setEnter1stYearRevenueForecast(500);

    }

    @When("the user selects the revenue forecast currency")
    public void the_user_selects_the_revenue_forecast_currency() throws InterruptedException {
        String actualSelectedCurrency = worldMapDataPage.getLaunchBudgetCurrency();
        String expectedSelectedCurrency = worldMapDataPage.get1stYearRevenueForecastCurrency();
        Assert.assertEquals(
                actualSelectedCurrency,
                expectedSelectedCurrency,
                "Currency selection mismatch! Expected: "
                        + expectedSelectedCurrency + " but found: " + actualSelectedCurrency
        );
    }

    @When("the user clicks on the Next button")
    public void the_user_clicks_on_the_next_button() throws InterruptedException {
        worldMapDataPage.clickOnNextButton();
    }

    @Then("the user should be navigated to the next page")
    public void the_user_should_be_navigated_to_the_next_page() {
        boolean isTitleUpdated = wait.until(ExpectedConditions.titleIs("BLE - Initial Tasks"));
        Assert.assertTrue(isTitleUpdated,"Page did not navigate to Initial Tasks page");
    }


    @Given("the user navigates to the Marketing section")
    public void the_user_navigates_to_the_marketing_section() throws InterruptedException {

    }


    @Then("the user selects the Marketing task")
    public void the_user_selects_the_marketing_task(DataTable dataTable) throws InterruptedException {
//        List<String> taskList = dataTable.asList();
//        for(String task: taskList){
//            initialTasks.select_tasks_Of_MarketPlace(task);
//        }

    }
    @Then("the Marketing task should be selected")
    public void the_marketing_task_should_be_selected() {

    }


    @Given("the user is on the marketing tasks")
    public void theUserIsOnTheMarketingTasks() {

    }

    @Given("the user navigates to the Launch Localisation section")
    public void the_user_navigates_to_the_launch_localisation_section() throws InterruptedException {
        initialTasks.select_Launch_Localization();
    }
    @When("the user selects GLOCAL global positioning and key message localisation")
    public void the_user_selects_glocal_global_positioning_and_key_message_localisation() throws InterruptedException {
        initialTasks.select_Global_Positioning_and_Key_Message_Localisation();
    }
    @When("the user selects localisation of messaging and materials")
    public void the_user_selects_localisation_of_messaging_and_materials() {

    }
    @When("the user selects CSS localisation and training-related tasks")
    public void the_user_selects_css_localisation_and_training_related_tasks() {

    }
    @When("the user selects required materials and CRM-related tasks")
    public void the_user_selects_required_materials_and_crm_related_tasks() throws InterruptedException {

    }

    @Given("the user is on the launch localisation page and navigates to the Market Access section")
    public void the_user_is_on_the_launch_localisation_page_and_navigates_to_the_Market_Access_section() throws InterruptedException {
        initialTasks.select_Market_Access();
    }

    @When("the user expands Market Access: Strategy, Value Dossier and Pricing")
    public void the_user_expands_market_access_strategy_value_dossier_and_pricing() throws InterruptedException {

    }

    @When("the user select Market Access: Strategy")
    public void the_user_select_market_access_strategy() throws InterruptedException {

    }

    @When("the user selects the following tasks of Market Access Strategy:")
    public void the_user_selects_the_following_tasks_of_market_access_strategy(io.cucumber.datatable.DataTable dataTable) throws InterruptedException {
        List<String> MarketAccessTasks =  dataTable.asList();
        for(String task : MarketAccessTasks){
            initialTasks.select_Market_Access_tasks(task);
        }
    }
    @When("the user expands Value Dossier, Evidence Generation & Value Communication")
    public void the_user_expands_value_dossier_evidence_generation_value_communication() throws InterruptedException {

    }
    @When("the user selects the following tasks of Value Dossier, Evidence Generation & Value Communication:")
    public void the_user_selects_the_following_tasks_of_value_dossier_evidence_generation_value_communication(io.cucumber.datatable.DataTable dataTable) {
        List<String> MarketAccessTasks =  dataTable.asList();
        for(String task : MarketAccessTasks){
            initialTasks.select_Market_Access_tasks(task);
        }
    }
    @When("the user expands Pricing")
    public void the_user_expands_pricing() throws InterruptedException {

    }
    @When("the user expands Market Access: Payer Stakeholders")
    public void the_user_expands_market_access_payer_stakeholders() throws InterruptedException {

    }
    @Then("the user selects Market Access: Payer Stakeholders tasks")
    public void the_user_selects_Market_Access_Payer_Stakeholders_tasks(DataTable dataTable) {
        List<String> MarketAccessTasks =  dataTable.asList();
        for(String task : MarketAccessTasks){
            initialTasks.select_Market_Access_tasks(task);
        }
    }

    @When("the user selects Regulatory Strategy")
    public void the_user_selects_regulatory_strategy() throws InterruptedException {
        initialTasks.select_Regulatory_Team();
    }

    @When("the user selects regulatory task")
    public void the_user_selects_regulatory_task(DataTable dataTable) throws InterruptedException {
        List<String> taskList = dataTable.asList();
        for(String task : taskList){
            initialTasks.select_Regulatory_Tasks(task);
        }
    }

    @Then("the Regulatory Team task should be selected")
    public void the_Regulatory_Team_task_should_be_selected() {

    }

    @Given("the user is on regulatory team task and moved on medical affairs task")
    public void the_user_is_on_regulatory_team_task_and_moved_on_medical_affairs_task() throws InterruptedException {
        initialTasks.select_Medical_Affairs();
    }
    @When("the user selects CoE/KOL/HCP Engagement and Education")
    public void select_coe_kol_hcp_engagement_and_education() {

    }

    @When("the user selects medical affairs task {string}")
    public void the_user_selects_medical_affairs_task(String string) throws InterruptedException {
        initialTasks.selectMedicalAffairsTasks(string);
    }

    @Then("the medical affairs task {string} should be selected")
    public void the_medical_affairs_task_should_be_selected(String string) {

    }

    @Given("the user is on the Patient Strategy task page")
    public void the_user_is_on_the_patient_strategy_task_page() throws InterruptedException {
        initialTasks.select_Patient_Strategy();
    }
    @When("the user selects the  Patient Strategy task {string}")
    public void the_user_selects_the_patient_strategy_task(String string) throws InterruptedException {
        initialTasks.selectPatientStrategyTasks(string);
    }
    @Then("the patient strategy tasks should be selected")
    public void the_patient_strategy_tasks_should_be_selected() {

    }

    @Given("the user navigates to the Forecasting section")
    public void the_user_navigates_to_the_forecasting_section() throws InterruptedException {
        initialTasks.select_Forecasting();
    }
    @When("the user selects the forecasting tasks {string}")
    public void the_user_selects_the_forecasting_tasks(String string) throws InterruptedException {
        initialTasks.selectForCastingTasks(string);
    }
    @Then("the forecasting tasks {string} should be selected")
    public void the_forecasting_tasks_should_be_selected(String string) {

    }

    @Given("the user navigates to the Commercial Effectiveness section")
    public void the_user_navigates_to_the_commercial_effectiveness_section() throws InterruptedException {
        initialTasks.select_Commercial_Effectiveness();
    }
    @When("the user selects the commercial effectiveness task {string}")
    public void the_user_selects_the_commercial_effectiveness_task(String string) {

    }
    @Then("the commercial effectiveness task {string} should be selected")
    public void the_commercial_effectiveness_task_should_be_selected(String string) {

    }

    @Given("the user navigates to the HR & Admin section")
    public void the_user_navigates_to_the_hr_admin_section() throws InterruptedException {
        initialTasks.select_HR_Admin();
    }

    @Given("the user navigates to the Tech Ops section")
    public void the_user_navigates_to_the_tech_ops_section() throws InterruptedException {
        initialTasks.select_TechOps();
    }
    @When("the user selects the tech Ops task {string}")
    public void the_user_selects_the_tech_ops_task(String string) {

    }
    @Then("the tech Ops task {string} should be selected")
    public void the_tech_ops_task_should_be_selected(String string) {

    }



    @Given("the user switches to the Niche view")
    public void the_user_switches_to_the_niche_view() throws InterruptedException {

    }
    @Given("the user navigates to the Product Preparation section")
    public void the_user_navigates_to_the_product_preparation_section() throws InterruptedException {

    }
    @When("the user selects brand strategy localisation tasks")
    public void the_user_selects_brand_strategy_localisation_tasks() {

    }
    @When("the user selects situational analysis and TPP related tasks")
    public void the_user_selects_situational_analysis_and_tpp_related_tasks() {

    }
    @When("the user selects GLOCAL global positioning and messaging localisation")
    public void the_user_selects_glocal_global_positioning_and_messaging_localisation() {

    }
    @When("the user selects localisation of messaging and materials of GLOCAL")
    public void the_user_selects_localisation_of_messaging_and_materials_of_glocal() {

    }

    @When("the user clicks on the Create Launch Plan button")
    public void the_user_clicks_on_the_create_launch_plan_button() throws InterruptedException {
        SharedState.setTid(taskListPage.getSectionWiseTaskCount());
        SharedState.setList(initialTasks.getCheckBoxId());
        initialTasks.clickOnLaunchPlanButton();
    }
    @Then("the launch plan should be created successfully")
    public void the_launch_plan_should_be_created_successfully() throws InterruptedException {
       Assert.assertFalse(SharedState.getTid().isEmpty() , "Launch plan creation failed — no tasks found");
    }

    @Given("the user has created a launch plan with selected tasks")
    public void the_user_has_created_a_launch_plan_with_selected_tasks() {

    }
    @When("the user navigates to the Task List page")
    public void the_user_navigates_to_the_task_list_page() {

    }
    @Then("the selected tasks should be displayed in the task list")
    public void the_selected_tasks_should_be_displayed_in_the_task_list() {

    }
    @Then("the user should be able to open each task")
    public void the_user_should_be_able_to_open_each_task() throws InterruptedException {
            taskListPage.selectTaskList(SharedState.getList());
    }

    @Given("the user is on the Dashboard page")
    public void the_user_is_on_the_dashboard_page() throws InterruptedException {
        dashBoardPage.selectDashboard();
    }
    @Then("the total task count should be displayed correctly")
    public void the_total_task_count_should_be_displayed_correctly() {

    }
    @When("the user clicks on the Total Tasks tile")
    public void the_user_clicks_on_the_total_tasks_tile() {

    }
    @Then("the user should be redirected to the Task List page showing all tasks")
    public void the_user_should_be_redirected_to_the_task_list_page_showing_all_tasks() {

    }
    @Then("the completed task count should be displayed correctly")
    public void the_completed_task_count_should_be_displayed_correctly() {

    }
    @When("the user clicks on the Completed Tasks tile")
    public void the_user_clicks_on_the_completed_tasks_tile() {

    }
    @Then("the user should be redirected to the Task List page showing completed tasks")
    public void the_user_should_be_redirected_to_the_task_list_page_showing_completed_tasks() {

    }
    @Then("the ongoing task count should be displayed correctly")
    public void the_ongoing_task_count_should_be_displayed_correctly() {

    }
    @When("the user clicks on the Ongoing Tasks tile")
    public void the_user_clicks_on_the_ongoing_tasks_tile() {

    }
    @Then("the user should be redirected to the Task List page showing ongoing tasks")
    public void the_user_should_be_redirected_to_the_task_list_page_showing_ongoing_tasks() {

    }
    @Then("the at risk task count should be displayed correctly")
    public void the_at_risk_task_count_should_be_displayed_correctly() {

    }
    @When("the user clicks on the At Risk Tasks tile")
    public void the_user_clicks_on_the_at_risk_tasks_tile() {

    }
    @Then("the user should be redirected to the Task List page showing at risk tasks")
    public void the_user_should_be_redirected_to_the_task_list_page_showing_at_risk_tasks() {

    }
    @Then("the delayed task count should be displayed correctly")
    public void the_delayed_task_count_should_be_displayed_correctly() {

    }
    @When("the user clicks on the Delayed Tasks tile")
    public void the_user_clicks_on_the_delayed_tasks_tile() {

    }
    @Then("the user should be redirected to the Task List page showing delayed tasks")
    public void the_user_should_be_redirected_to_the_task_list_page_showing_delayed_tasks() {

    }
    @Then("the section-wise functional task counts should match the selected tasks")
    public void the_section_wise_functional_task_counts_should_match_the_selected_tasks() {
        System.out.println(SharedState.getTid());
    }
}
