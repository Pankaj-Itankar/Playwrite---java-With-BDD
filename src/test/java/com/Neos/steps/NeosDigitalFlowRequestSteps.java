package com.Neos.steps;

import com.Neos.base.BaseTest;
import com.Neos.neosPage.DigitalFlowRequestPage;
import com.Neos.neosPage.UserManagementPrivilegePage;
import com.microsoft.playwright.Page;
import io.cucumber.java.en.Then;
import org.testng.Assert;

import java.util.List;

public class NeosDigitalFlowRequestSteps {
    private Page page;
    DigitalFlowRequestPage digitalFlowRequestPage;
    public NeosDigitalFlowRequestSteps() {
        page= BaseTest.getPageInstance();
        this.digitalFlowRequestPage = new DigitalFlowRequestPage(page);
    }


    @Then("I should see the Digital Flow option and click on it")
    public void i_should_see_the_digital_flow_option_and_click_on_it() {
       digitalFlowRequestPage.clickOnDigitalFlowTab();
    }
    @Then("I should see Digital Flow Request and click on it")
    public void i_should_see_digital_flow_request_and_click_on_it() {
        digitalFlowRequestPage.clickOnDigitalFlowRequestTab();
    }
    @Then("I should see the fields as Date Range, Tracking Id and Flow Type with Submit and Reset button and New Request button")
    public void i_should_see_the_fields_as_date_range_tracking_id_and_flow_type_with_submit_and_reset_button_and_new_request_button() {
        digitalFlowRequestPage.validatingUIOfDigitalFlowRequest();
    }
    @Then("I should see the data table with header as on Digital Flow Request page as")
    public void i_should_see_the_data_table_with_header_as_on_digital_flow_request_page_as(io.cucumber.datatable.DataTable dataTable) {
        List<String> actual = digitalFlowRequestPage.digitalFlowRequestTableHeader();
        List<String> expected = dataTable.asList();
        Assert.assertEquals(expected, actual);
    }

    @Then("I should see the Flow Type dropdown and click on it")
    public void i_should_see_the_flow_type_dropdown_and_click_on_it() {
        digitalFlowRequestPage.clickOnFlowType();
    }
    @Then("I should see the options in Flow Type dropdown as")
    public void i_should_see_the_options_in_flow_type_dropdown_as(io.cucumber.datatable.DataTable dataTable) {
        List<String> actual = digitalFlowRequestPage.flowTypeOptions();
        List<String> expected = dataTable.asList();
        Assert.assertEquals(expected, actual,"Flow type dropdown options are mismatch");
    }





}
