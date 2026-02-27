package com.Neos.steps;

import com.Neos.base.BaseTest;
import com.Neos.neosPage.ReportsUsageReportsPage;
import com.microsoft.playwright.Page;
import io.cucumber.java.en.Then;
import org.testng.Assert;

import java.util.List;

public class NeosUserReportsSteps {
    Page page;
    ReportsUsageReportsPage reportsUsageReportsPage;
        public NeosUserReportsSteps(){
            this.page = BaseTest.getPageInstance();
            this.reportsUsageReportsPage = new ReportsUsageReportsPage(page);
        }

    @Then("I should see the Reports option and click on it")
    public void i_should_see_the_reports_option_and_click_on_it() {
        reportsUsageReportsPage.clickOnReportsTab();
    }
    @Then("I should see Usage Reports submenu and click on it")
    public void i_should_see_usage_reports_submenu_and_click_on_it() {
        reportsUsageReportsPage.clickOnUsageReportSubMenu();
    }
    @Then("I should see the fields as Date Range, Report Type with Submit and Reset button and New Request button")
    public void i_should_see_the_fields_as_date_range_report_type_with_submit_and_reset_button_and_new_request_button() {
        reportsUsageReportsPage.validatingUIOfUsageReport();
    }
    @Then("I should see the data table with header as on Usage report page as")
    public void i_should_see_the_data_table_with_header_as_on_usage_report_page_as(io.cucumber.datatable.DataTable dataTable) {
        List<String> actual = reportsUsageReportsPage.usageReportHeader();
        List<String> expected = dataTable.asList();
        Assert.assertEquals(expected, actual,"Header of Usage report page are mismatch");
    }
    @Then("I should see the Report Type dropdown and click on it")
    public void i_should_see_the_report_type_dropdown_and_click_on_it() {
        reportsUsageReportsPage.clickOnReportTypeDropDown();
    }
    @Then("I should see the options in Report Type dropdown as")
    public void i_should_see_the_options_in_report_type_dropdown_as(io.cucumber.datatable.DataTable dataTable) {
        List<String> actual = reportsUsageReportsPage.reportTypeOptions();
        List<String> expected = dataTable.asList();
        Assert.assertEquals(expected, actual,"Report type dropdown options are mismatch");
    }
    @Then("Enter the Report ID as {string}")
    public void enter_the_report_id_as(String string) {
        reportsUsageReportsPage.SerchFunctionality(string);
    }



}
