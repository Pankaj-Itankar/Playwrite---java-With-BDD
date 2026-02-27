package com.Neos.steps;

import com.Neos.base.BaseTest;
import com.Neos.neosPage.Consent_TemplatePage;
import com.Neos.reporting.ExtentManager;
import com.Neos.utility.Utility;
import com.microsoft.playwright.Page;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import org.testng.Assert;

import java.util.List;

public class NeosConsentTemplateSteps {
   private Consent_TemplatePage consentTemplatePage;
   private Page page;
    public NeosConsentTemplateSteps(){
        page = BaseTest.getPageInstance();
        this.consentTemplatePage = new Consent_TemplatePage(page);
    }

    @Then("I should see the Consent Management option and click on it")
    public void i_should_see_the_consent_management_option_and_click_on_it() {
        consentTemplatePage.clickOnConsentManagementMenu();
        ExtentManager.getTest().info("Consent Management option has been clicked");
    }
    @Then("I should see Consent Template and click on it")
    public void i_should_see_consent_template_and_click_on_it() {
     consentTemplatePage.clickOnConsentTemplateSubMenu();
    }
    @Then("I should see the table of existing consent template table with the Header as")
    public void i_should_see_the_table_of_existing_consent_tepmplate_table_with_the_header_as(DataTable dataTable) {
        List<String> actual = consentTemplatePage.checkHeaderOfAddedConsent();
        List<String> expected = dataTable.asList();
        Assert.assertEquals(actual,expected,"Header are mismatch");
        ExtentManager.getTest().info("existing consent tempalete header validated");
    }
    @Then("i should see the ADDTemplate Button")
    public void i_should_see_the_add_template_button() {
        Assert.assertTrue(consentTemplatePage.addTemplateButton());
    }

    @When("Click on the Add Template Button")
    public void click_on_the_add_template_button() {
        consentTemplatePage.clickOnAddButton();
        ExtentManager.getTest().info("Add Template button clicked");
    }
    @Then("New Consent Template page should be load")
    public void new_consent_template_page_should_be_load() {
        consentTemplatePage.newConsentPageLoaded();
    }
    @Then("Fill the Consent Template details as  Consent Template name as AutomationWithAutomaticwithSysteamDate&Time")
    public void fill_the_consent_template_details_as_consent_template_name_as() {
        consentTemplatePage.fillingConsenttemplateNameForautomatic();
        ExtentManager.getTest().info("Consent Template name has been filled");
    }
    @Then("Fill the Consent Template details as  Consent Template name as {string}")
    public void fill_the_consent_template_details_as_consent_template_name_as(String string) {
      System.out.println("ok");
    }

    @Then("Filling Consent Template code same with Consent Template name.")
    public void filling_consent_template_code_same_with_consent_template_name() {
        consentTemplatePage.fillingConsenttemplateCodeForautomatic();
        ExtentManager.getTest().info("Consent Template code has been filled");
    }
    @Then("fill redirection Url as {string}")
    public void fill_redirection_url_as(String string) {
        consentTemplatePage.fillRedirectionUrl(string);
        ExtentManager.getTest().info("Redirection Url has been filled");
    }
    @Then("filled description as per {string}")
    public void filled_discription_as_per(String string) {
     consentTemplatePage.fillingConsenttemplateDiscription(string);
     ExtentManager.getTest().info("Discription has been filled");
    }

    @Then("Click on the Consent Details: and fill the details with Analytics Run Mode as {string}")
    public void click_on_the_consent_details_and_fill_the_details_with_analytics_run_mode_as(String string) {
       consentTemplatePage.clickOnconsentDetatilsPannel();
       consentTemplatePage.clickOnAnalyticModeAutomatic();
       ExtentManager.getTest().info("Analytics Run Mode has been selected as"+ string);
    }
    @Then("we should able to see  Data Readiness Mode and Execution Timeout dropdown")
    public void we_should_able_to_see_data_readiness_mode_and_execution_timeout_dropdown() {
        consentTemplatePage.dataRedinessAndExecutionTimeDropdown();
        ExtentManager.getTest().info("Data Readiness Mode and Execution Timeout has been visible");
    }

//    @Then("Select value for Data Readiness Mode is {string}")
//    public void select_value_for_data_readiness_mode_is(String string, DataTable dataTable) {
//      List actual = consentTemplatePage.validationDataredinessOption();
//      List expected = dataTable.asList();
//      Assert.assertEquals(actual,expected,"Data readiness option are mismatch");
//      ExtentManager.getTest().info("Data readiness options are "+actual.toString());
//      ExtentManager.getTest().info("Data Readiness Mode has been selected");
//    }

    @Then("validation value for Data Readiness Mode")
    public void validation_value_for_data_readiness_mode(io.cucumber.datatable.DataTable dataTable) {
        List actual = consentTemplatePage.validationDataredinessOption();
      List expected = dataTable.asList();
      System.out.println(actual);
      System.out.println(expected);
      Assert.assertEquals(actual,expected,"Data readiness option are mismatch");
    }

    @Then("Select value Data Readiness Mode is {string}")
    public void select_value_data_readiness_mode_is(String string) {
        consentTemplatePage.selectingDataRedinessOption(string);
    }


    @Then("Select Execution Timeout form the dropdown as {string}")
    public void select_execution_timeout_form_the_dropdown_as(String string,DataTable dataTable) {
        List actual = consentTemplatePage.validationExecutionTimeOption();
        List expected = dataTable.asList();
        Assert.assertEquals(actual,expected,"Execution timeout option are mismatch");
        consentTemplatePage.selectingExecutionTimeOption(string);
        ExtentManager.getTest().info("Execution Timeout has been selected");
    }
    @Then("Select the Sahamati Template Code code as {string}")
    public void select_the_sahamati_template_code_code_as(String string,DataTable dataTable) {
        List actual = consentTemplatePage.validationSamatiTemplate();
        List expected = dataTable.asList();
        Assert.assertEquals(actual,expected,"Samati template code option are mismatch");
        consentTemplatePage.selectValueFromSamatiTemplate(string);
        ExtentManager.getTest().info("Samati Template code has been selected");

    }
    @Then("Click on Submit Button.")
    public void click_on_submit_button() {
        consentTemplatePage.submitbuttonClicked();
    }

    @Then("Click on Yes button for the confirmation of submit")
    public void click_on_submit_button_for_the_confirmation_of_submit_template() {
        consentTemplatePage.confirmationYesTempateSubmition();
    }

}
