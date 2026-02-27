package com.Neos.steps;

import com.Neos.neosPage.Flex_AnalyticsPage;
import com.Neos.neosPage.PDF_FlexAnalytics;
import com.microsoft.playwright.Page;
import io.cucumber.java.en.Then;
import org.testng.Assert;

import java.util.List;

public class NeosFlexAnalyticsSteps {
    private PDF_FlexAnalytics pdf_flexAnalytics;
    private Flex_AnalyticsPage flex_AnalyticsPage;
    private Page page;
    public NeosFlexAnalyticsSteps(){
        page = com.Neos.base.BaseTest.getPageInstance();
        this.pdf_flexAnalytics = new PDF_FlexAnalytics(page);
        this.flex_AnalyticsPage = new Flex_AnalyticsPage(page);
    }
//    @Then("I should see the Analytic option and click on it")
//    public void i_should_see_the_analytic_option_and_click_on_it() {
//        pdf_flexAnalytics.clickOnAnalyticTab();
//    }
    @Then("I should see Flex Analytic and click on it")
    public void i_should_see_Flex_Analytic_and_click_on_it() {
        flex_AnalyticsPage.clickOnFlexAnalyticsTab();
    }

    @Then("i should able to see datatable with header as on flex analytic page as")
    public void i_should_able_to_see_datatable_with_header_as(io.cucumber.datatable.DataTable dataTable) {
        List<String> actual = flex_AnalyticsPage.getFlexAnalyticsTabHeader();
        List <String> expected = dataTable.asList();
        Assert.assertEquals(actual,expected,"PDF Analytics History table header is mismatch");
    }
    @Then("Ishould able to click on date range filed")
    public void ishould_able_to_click_on_date_range_filed() {
        flex_AnalyticsPage.clickOnDatePicker(); }

    @Then("I should able to select status")
    public void i_should_able_to_select_status() {
        flex_AnalyticsPage.clickOnFlexAnalyticsTab();
    }
    @Then("I should able to enter tracking id in tracking id field")
    public void i_should_able_to_enter_tracking_id_in_tracking_id_field() {
        flex_AnalyticsPage.clickOnTrackingIdField();
    }
    @Then("I should able to enter created by name in created by field")
    public void i_should_able_to_enter_created_by_name_in_created_by_field() {
        flex_AnalyticsPage.clickOnCreatedByDropDown();
    }
}
