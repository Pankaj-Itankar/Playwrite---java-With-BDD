package com.Neos.steps;

import com.Neos.base.BaseTest;
import com.Neos.neosPage.AAOnboardPage;
import com.microsoft.playwright.Page;
import io.cucumber.java.en.Then;
import org.testng.Assert;

import java.util.List;

public class AAOnboardSteps {
    Page page;
    AAOnboardPage onboardAAPage;
        public AAOnboardSteps(){
            page = BaseTest.getPageInstance();
            this.onboardAAPage = new AAOnboardPage(page);
        }

    @Then("I should see the AA Management option and click on it")
    public void i_should_see_the_aa_management_option_and_click_on_it() {
       onboardAAPage.clickonAAMangementTab();
    }
    @Then("I should see AA onbording submenu and click on it")
    public void i_should_see_aa_onbording_submenu_and_click_on_it() {
        onboardAAPage.clickonAAOnboardMenu();
    }
    @Then("I should see the search box with label as Search by AA name")
    public void i_should_see_the_search_box_with_label_as_search_by_aa_name() {
        onboardAAPage.searchButtonIsVisible();
    }
    @Then("I should see the data table with header as")
    public void i_should_see_the_data_table_with_header_as(io.cucumber.datatable.DataTable dataTable) {
        List <String> actual = onboardAAPage.getOnboardAAHeader();
        List <String> expected = dataTable.asList();
        Assert.assertEquals(actual,expected,"AA Onboarded page headers are mismatch");
    }

    @Then("I should see the Onboard button and click on it")
    public void i_should_see_the_onboard_button_and_click_on_it() {
        onboardAAPage.clickOnOnboardAAButton();
    }
    @Then("I should see filleds are like Name, Status, Redirection secrete, custom webview url, custom Base Url")
    public void i_should_see_filleds_are_like_name_status_redirection_secrete_custom_webview_url_custom_base_url() {
        onboardAAPage.uIvalidationOfNewOnboardPopup();
    }
    @Then("I shloud able to see submit and cancel button")
    public void i_shloud_able_to_see_submit_and_cancel_button() {
        onboardAAPage.buttonOnnewOnboard();
    }
    @Then("click on the close button")
    public void click_on_the_close_button() {
        onboardAAPage.newonboardingCancleButton();
    }

    @Then("I should see the action button with dropdown options as")
    public void i_should_see_the_action_button_with_dropdown_options_as(io.cucumber.datatable.DataTable dataTable) {
        onboardAAPage.clickOnOnboardedActionButton();
            List<String> actual = onboardAAPage.actionButtonMenu();
        List<String> expected = dataTable.asList();
        Assert.assertEquals(actual,expected,"Action button dropdown options are mismatch");
    }

}
