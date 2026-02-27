package com.Neos.steps;

import com.Neos.base.BaseTest;
import com.Neos.neosPage.Cr_ManagmentPage;
import com.Neos.reporting.ExtentManager;
import com.microsoft.playwright.Page;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import org.testng.Assert;

import java.util.List;

public class NeosCR_managmentSteps {
    private Cr_ManagmentPage crManagmentPage;
    private Page page;
    public NeosCR_managmentSteps() {
        page = BaseTest.getPageInstance();
        this.crManagmentPage = new Cr_ManagmentPage(page);
    }

    @When("I do mouseover on vertical sidebar")
    public void i_do_mouseover_on_vertical_sidebar() {
       crManagmentPage.moveTOSidebar();
    }
    @Then("I should see the CR Management option and click on it")
    public void i_should_see_the_cr_Management_option_and_click_on_it() {
       crManagmentPage.clickOnCrManagementLink();
    }
    @Then("Post click on CR Management I should see below options")
    public void post_click_on_cr_Management_i_should_see_below_options(DataTable dataTable) {
        List<String> actual = crManagmentPage.checkCrMangejmentSubMenuIsVisible();
        List<String> expected = dataTable.asList();
        Assert.assertEquals(expected,actual,"CR Management Sub Menu items are mismatch");
        ExtentManager.getTest().info("CR Management Sub Menu items are visible");
    }
    @Then("while click on Account Aggregator to validate page.")
    public void while_click_on_account_aggregator_to_validate_page(){
        crManagmentPage.clickOnAATab();
        ExtentManager.getTest().info("Clicked on Account Aggregator Tab");
    }
    @Then("I should see the list of onboarded Account Aggregators with details")
    public void i_should_see_the_list_of_onborded_account_aggregators_with_details(DataTable dataTable) {
      List <String> actual=  crManagmentPage.validateOnboardedPageHeader();
      List <String> expected= dataTable.asList();
      Assert.assertEquals(actual,expected,"AA Onboarded page headers are mismatch");
      ExtentManager.getTest().info("AA Onboarded page headers are visible");
    }
    @Then("validate How much aggregators are onboarded in the list.")
    public void validate_how_much_aggregators_are_onboarded_in_the_list() {
        crManagmentPage.numberOFOnborder();
        ExtentManager.getTest().info("Counted number of onboarded AA");
    }
    @Then("I should see the Search Box with as {string}.")
    public void i_should_see_the_search_box_with_as(String string) {
        Assert.assertTrue(crManagmentPage.searchBoxofPage(),"Search box is not visible on AA Onboarded page");
    }

    @Then("while click on Financial Information Provider to validate page.")
    public void while_click_on_financial_information_provider_to_validate_page() {
        crManagmentPage.clickOnFIPTab();
        ExtentManager.getTest().info("Clicked on Financial Information Provider Tab");
    }
    @Then("I should see the list of onborded Financial Information Provider with details")
    public void i_should_see_the_list_of_onborded_financial_information_provider_with_details(DataTable dataTable) {
       List <String> actual= crManagmentPage.validateOnboardedPageHeader();
       List <String> expected= dataTable.asList();
       Assert.assertEquals(actual,expected,"FIP Onboarded page headers are mismatch");
       ExtentManager.getTest().info("FIP Onboarded page headers are visible");
    }
    @Then("validate How much Financial Information Provider are onboarded in the list.")
    public void validate_how_much_financial_information_provider_are_onboarded_in_the_list() {
        crManagmentPage.numberOFOnborder();
        ExtentManager.getTest().info("Counted number of onboarded FIP");
    }


}
