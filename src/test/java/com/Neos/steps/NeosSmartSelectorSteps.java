package com.Neos.steps;

import com.Neos.neosPage.SmartSelectorPage;
import com.Neos.reporting.ExtentManager;
import com.microsoft.playwright.Page;
import io.cucumber.java.en.Then;
import org.testng.Assert;

import java.util.List;

public class NeosSmartSelectorSteps {
    Page page;
    SmartSelectorPage smartSelectorPage;
        public NeosSmartSelectorSteps() {
            page = com.Neos.base.BaseTest.getPageInstance();
            this.smartSelectorPage = new SmartSelectorPage(page);
        }

    @Then("I should see the option as Smart Selector and click on it")
    public void i_should_see_the_option_as_smart_selector_and_click_on_it() {
        smartSelectorPage.clickonSmartsectorSubMenu();
    }
    @Then("I should see button Add Selector button, Search by name, manage priority button on Smart Selector page")
    public void i_should_see_button_add_selector_button_search_by_name_manage_priority_button_on_smart_selector_page() {
        smartSelectorPage.searchBoxIsVisible();
        smartSelectorPage.addselectorIsVisible();
            smartSelectorPage.visiblityOfMangePriority();
    }
    @Then("I should see the data table with header on Smart Selector page")
    public void i_should_see_the_data_table_with_header_on_smart_selector_page(io.cucumber.datatable.DataTable dataTable) {
        List <String> actual = smartSelectorPage.getTableHeaderOfSmartSelector();
        List <String> expected = dataTable.asList();
        Assert.assertEquals(actual,expected,"Smart Selector page table headers are mismatch");
        ExtentManager.getTest().info("Smart selector UI validation done");
    }
    @Then("I should see the Add Selector button and click on it")
    public void i_should_see_the_add_selector_button_and_click_on_it() {
        smartSelectorPage.clickOnAddSelectorButton();
    }
    @Then("I should see the fields as Name, Account Aggregator, status and Description Fields        Then x")
    public void i_should_see_the_fields_as_name_account_aggregator_status_and_description_fields_then_x() {
        smartSelectorPage.addSlectorUI();
    }
    @Then("I should see the rule and rulset button")
    public void i_should_see_the_rule_and_rulset_button() {
        smartSelectorPage.addSelectorRuleButton();
    }
    @Then("I should see the Submit, clear and cancel button")
    public void i_should_see_the_submit_clear_and_cancel_button() {
        smartSelectorPage.addSelectorDecisionButton();
    }

}
