//package org.BrandlaunchX;
//
//import org.BrandlaunchX.base.BaseTest;
//import org.BrandlaunchX.base.DriverManager;
//import org.BrandlaunchX.pages.function.InitialTasks;
//import org.testng.annotations.BeforeTest;
//import org.testng.annotations.Test;
//
//public class InitialTasksTest extends BaseTest {
//
//    protected InitialTasks initialTasks;
//
//    @BeforeTest
//    public void getObject(){
//        initialTasks = new InitialTasks(DriverManager.getDriver());
//    }
//
//    @Test(priority = 0)
//    public void verify_initial_Tasks_Launch_Plan(){
//
//    }
//
//    @Test(priority = 1)
//    public void verify_Market_Place(){
//
//    }
//
//    @Test(priority = 2)
//    public void Select_Market_Place_task_to_finalise_Launch_Plan() throws InterruptedException {
//        initialTasks.select_Brand_Strategy_Localisation_Of_MarketPlace();
//    }
//
//
//    @Test(priority = 3)
//    public void verify_Launch_Localization() throws InterruptedException {
//        initialTasks.select_Launch_Localization();
//    }
//
//    @Test(priority = 4)
//    public void Select_Launch_Localization_task_to_finalise_Launch_Plan() throws InterruptedException {
//        initialTasks.select_Global_Positioning_and_Key_Message_Localisation();
//    }
//
//    @Test(priority = 5)
//    public void verify_Market_Access() throws InterruptedException {
//        initialTasks.select_Market_Access();
//    }
//
////    @Test(priority = 6)
////    public void Select_Market_Access_task_to_finalise_Launch_Plan() throws InterruptedException {
////        initialTasks.select_Market_Access_tasks();
////    }
//
//    @Test(priority = 7)
//    public void verify_Regulatory_Team() throws InterruptedException {
//        initialTasks.select_Regulatory_Team();
//    }
//
//    @Test(priority = 8)
//    public void verify_Medical_Affairs() throws InterruptedException {
//        initialTasks.select_Medical_Affairs();
//    }
//
//    @Test(priority = 9)
//    public void verify_Patient_Strategy() throws InterruptedException {
//        initialTasks.select_Patient_Strategy();
//    }
//
//    @Test(priority = 10)
//    public void verify_Forecasting() throws InterruptedException {
//        initialTasks.select_Forecasting();
//    }
//
//    @Test(priority = 11)
//    public void verify_Commercial_Effectiveness() throws InterruptedException {
//        initialTasks.select_Commercial_Effectiveness();
//    }
//
//    @Test(priority = 12)
//    public void verify_HR_Admin() throws InterruptedException {
//        initialTasks.select_HR_Admin();
//    }
//
//    @Test(priority = 13)
//    public void verify_TechOps() throws InterruptedException {
//        initialTasks.select_TechOps();
//    }
//
//    @Test(priority = 14)
//    public void verify_Finance() throws InterruptedException {
//        initialTasks.select_Finance();
//    }
//
//    @Test(priority = 15)
//    public void verify_Manufacturing() throws InterruptedException {
//        initialTasks.select_Manufacturing();
//    }
//
//    @Test(priority = 16)
//    public void verify_niche_tasks() throws InterruptedException {
//        initialTasks.selectNicheTab();
//    }
//
//    @Test(priority = 17)
//    public void Select_niche_Product_sections() throws InterruptedException {
//        initialTasks.selectProduct();
//    }
//
//    @Test(priority = 18)
//    public void select_niche_Internal_Section() throws InterruptedException{
//        initialTasks.selectInternal();
//    }
//
//    @Test(priority = 19)
//    public void select_niche_External_Section() throws InterruptedException{
//        initialTasks.selectExternal();
//    }
//
//    @Test(priority = 20)
//    public void click_On_Launch_Plan_Button() throws InterruptedException{
//        initialTasks.clickOnLaunchPlanButton();
//    }
//
//}
