package com.Neos.steps;

import com.Neos.base.BaseTest;
import com.Neos.neosPage.DashboardPage;
import com.Neos.reporting.ExtentManager;
import com.microsoft.playwright.Page;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import org.testng.Assert;

import java.util.List;

public class NeosDashboardStep {
    private final DashboardPage dashboardPage;
    private Page page;

    public NeosDashboardStep() {
        page = BaseTest.getPageInstance();;
        this.dashboardPage = new DashboardPage(page);
    }

    @When("By default OverView Page is visible")
    public void bydefault_over_view_page_is_visible() {
        Assert.assertTrue(dashboardPage.overViewTabIsVisible(),"OverView Tab is not visible");
        ExtentManager.getTest().info("By default OverView Page of Dashboard");
    }
    @Then("I should see the dashboard elements")
    public void i_should_see_the_over_view_dashboard_elements(DataTable dataTable) {
        List<String> expectedElements = dataTable.asList();
            List<String> actualMetrics = dashboardPage.tabListValiadtion();
            Assert.assertEquals(expectedElements, actualMetrics, "Dashboard metrics mismatch");
            ExtentManager.getTest().info("ALl buttons are visible on Dashboard page");

        }
    @Then("I should see the DatePicker section")
    public void i_should_see_the_date_picker_section() {
        dashboardPage.datePickerVisible();
        ExtentManager.getTest().info("date picker is visible on Dashboard page");
    }
    @Then("I should able to select date range of Last Month")
    public void i_should_able_to_select_date_range_of_last_month() {
        dashboardPage.selectDateRangeFromDatePicker();
        ExtentManager.getTest().info("Able to select date range of Last Month from date picker");

    }

    @Then("I should see the summary cards for:")
    public void i_should_see_the_summary_cards(DataTable dataTable) {
        List<String> ecpectedList= dataTable.asList();
        List<String> actualList= dashboardPage.matricsGridSectionValiadtion();
        Assert.assertEquals(actualList,ecpectedList,"Matrics Grid section mismatch");
        }

    @Then("I should see value of cards Total Users, Active Users, Total Consents, PDF Uploads")
    public void i_should_see_value_of_cards_change_for() {
       Assert.assertTrue(dashboardPage.matricsGridItemValueValiadtion(),"value of cards is not visible");
       ExtentManager.getTest().info("value of cards is visible on OverView page");

    }
    @Then("I should see the percentage cards Total Users, Active Users, Total Consents, PDF Uploads")
    public void i_should_see_the_percentage_cards_total_users_active_users_total_consents_pdf_uploads() {
    Assert.assertTrue(dashboardPage.matricsGridItemPercentageChangeValiadtion(),"percentage cards is not visible");
    }
    @Then("User Activity Trend and User Status Distribution graphs are visible on OverView page")
    public void user_activity_trend_and_user_status_distribution_graphs_are_visible_on_over_view_page() {
        Assert.assertTrue(dashboardPage.overViewGraphsSectionIsVisible());

    }
    @When("I click on Consents button")
    public void i_click_on_consents_tab() {
        dashboardPage.consetButtonClick();
        ExtentManager.getTest().info("Consent button is clicked on Dashboard page");
    }
    @Then("I should see the Consent cards on Consent page for:")
    public void i_should_see_the_consent_cards_on_consent_page_for(DataTable dataTable) {

       List<String> actualList = dashboardPage.consentCardsValiadtion();
       List<String> expectedList= dataTable.asList();
       Assert.assertEquals(actualList,expectedList,"Consent Cards mismatch");
    }

    @Then("I should see the values and percentage of cards for Consent cards")
    public void values_are_visible_and_percentage_of_cards_for_consent_cards() {
        Assert.assertTrue(dashboardPage.consentCardValueValiadtion(),"cansent cards values and percentage are not visible");
    }

    @Then("I should see the Consent Creation Trend And AA-wise Consent Distribution graph on Consent page")
    public void i_should_see_the_consent_creation_trend_and_aa_wise_consent_distribution_graph_on_consent_page() {
       Assert.assertTrue(dashboardPage.consentPageGraphValidation());
       ExtentManager.getTest().info("dashboard Consent page validated");
    }

    @When("I click on FI Requests button")
    public void i_click_on_fi_requests_button() {
        dashboardPage.fiRequestButtonClick();
        ExtentManager.getTest().info("FI Request button is clicked on Dashboard page");
    }
    @Then("I should see the FI Requests cards on FI Requests page for:")
    public void i_should_see_the_fi_requests_cards_on_fi_requests_page_for(DataTable dataTable) {
       List <String> actual = dashboardPage.fiRequestCardsValiadtion();
         List<String> expected= dataTable.asList();
            Assert.assertEquals(actual,expected,"FI Request Cards mismatch");
    }
    @Then("I should see the values and percentage of cards for FI Requests cards")
    public void i_should_see_the_values_and_percentage_of_cards_for_fi_requests_cards() {
        dashboardPage.fiRequestCardValueValiadtion();
        Assert.assertTrue(dashboardPage.fiRequestCardValueValiadtion(),"FI Request Cards values and percentage are not visible");
    }
    @Then("I should see the FI Request Trend And Common Failure Reasons graph on FI Requests")
    public void i_should_see_the_fi_request_trend_and_Common_Failure_Reasons_graph_on_fi_requests() {
        dashboardPage.fiRequestPageGrpaphValidation();
        Assert.assertTrue(dashboardPage.fiRequestPageGrpaphValidation(),"FI Request Graphs,value and percentage are not visible");
        ExtentManager.getTest().info("Fi request page validated on Dashboard page");
    }
    @When("I click on FI Data button")
    public void i_click_on_fi_data_button() {
        dashboardPage.fiDataButtonClick();
        ExtentManager.getTest().info("FI Data button is clicked on Dashboard page");
    }
    @Then("I should see the FI Data cards on FI Data page for:")
    public void i_should_see_the_fi_data_cards_on_fi_data_page_for(DataTable dataTable) {
        List actual = dashboardPage.fiDataCardsValiadtion();
        List<String> expected= dataTable.asList();
        Assert.assertEquals(actual,expected,"FI Data Cards mismatch");
    }
    @Then("I should see values and percentage of cards for FI Data cards")
    public void values_are_visible_and_percentage_of_cards_for_fi_data_cards() {
        Assert.assertTrue(dashboardPage.fiDataCardValueValiadtion(),"FI Data Cards values and percentage are not visible");
    }
    @Then("I should see FI Data Fetch Trend and Common Failure Reasons graph on FI Data page")
    public void i_should_see_fi_data_fetch_trend_and_common_failure_reasons_graph_on_fi_data_page() {
        Assert.assertTrue(dashboardPage.fiDataPageGraphValidation(),"FI Data Graphs,value and percentage are not visible");
        ExtentManager.getTest().info("Fi Data page validated on Dashboard page");
    }

    @When("I click on Analytics button")
    public void i_click_on_analytics_button() {
       dashboardPage.analyticsButtonClick();
       ExtentManager.getTest().info("Analytics button is clicked on Dashboard page");
    }
    @Then("I should see the Analytics cards on Analytics page for:")
    public void i_should_see_the_analytics_cards_on_analytics_page_for(io.cucumber.datatable.DataTable dataTable) {
       List actual = dashboardPage.analyticsCardsValiadtion();
        List<String> expected= dataTable.asList();
        Assert.assertEquals(actual,expected,"Analytics Cards mismatch");
    }
    @Then("I should see values and percentage of cards for Analytics cards")
    public void i_should_see_values_and_percentage_of_cards_for_analytics_cards() {
        Assert.assertTrue(dashboardPage.analyticsCardValueValiadtion(),"Analytics Cards values and percentage are not visible");
    }
    @Then("I should see Reports Generated Trend and Report Type Distribution graph on Analytics page")
    public void i_should_see_reports_generated_trend_and_report_type_distribution_graph_on_analytics_page() {
     Assert.assertTrue(dashboardPage.analyticsPageGraphValidation(),"Analytics Graphs,value and percentage are not visible");}

}
