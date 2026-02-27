package com.Neos.steps;

import com.Neos.base.BaseTest;
import com.Neos.neosPage.ConfigurationPage;
import com.microsoft.playwright.Page;
import io.cucumber.java.en.Then;
import org.testng.Assert;

import java.util.List;

public class NeosConfigurationTabSteps {
    Page page;
    ConfigurationPage configurationPage;
    public NeosConfigurationTabSteps() {
        page = BaseTest.getPageInstance();
        this.configurationPage = new ConfigurationPage(page);
    }

    @Then("I should see the Configuration tab option and click on it")
    public void i_should_see_the_configuration_tab_option_and_click_on_it() {
        configurationPage.clickOnConfigurationTab();
    }
    @Then("I should see the Event Notification tab and click on it")
    public void i_should_see_the_event_notification_tab_and_click_on_it() {
        configurationPage.clickOnEventNotificationSubMenu();
    }
    @Then("I should see the fields as Event Type, Description, Status and Created By and Action")
    public void i_should_see_the_fields_as_event_type_description_status_and_created_by_and_action() {
        configurationPage.searchBoxIsVisible();
        configurationPage.addButtonIsVisible();
        configurationPage.actionButtonIsVisible();
    }

    @Then("On Envent Notification we should able to see header as")
    public void on_envent_notification_we_should_able_to_see_header_as(io.cucumber.datatable.DataTable dataTable) {
        List<String> actual = configurationPage.getTableHeaderOfEventNotification();
        List<String> expected = dataTable.asList();
        Assert.assertEquals(actual,expected,"Event Notification table header are mismatch");
    }
    @Then("in Action button we should have options as")
    public void in_action_button_we_should_have_options_as(io.cucumber.datatable.DataTable dataTable) {
//        configurationPage.clickOnActionButton();
        List<String> actual = configurationPage.getActionButtonMenu();
        List <String> expected = dataTable.asList();
        Assert.assertEquals(actual,expected,"Action button dropdown options are mismatch");

    }
    @Then("Click on Encryption Decryption tab")
    public void click_on_encryption_decryption_tab() {
        configurationPage.clickOnEncryptDecriptSubMenu();
    }
    @Then("I should able to see Enctiption and DIcription frame")
    public void i_should_able_to_see_enctiption_and_d_icription_frame() {
        configurationPage.encryptionDecriptionFrameIsVisible();
    }
    @Then("Click on Bureau Settings tab")
    public void click_on_bureau_settings_tab() {
        configurationPage.clickOnBureauSettingSubMenu();
    }
    @Then("I should able to see the fields as UserId, Password, custtomer ID, customer Name with submit button")
    public void i_should_able_to_see_the_fields_as_user_id_password_custtomer_id_customer_name_with_submit_button() {
        configurationPage.bureauSettingFieldsIsVisible();
    }


}
