package com.Neos.steps;

import com.Neos.base.BaseTest;
import com.Neos.neosPage.UserMangmentUserPage;
import com.Neos.reporting.ExtentManager;
import com.microsoft.playwright.Page;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.List;

public class NeoseUserManagmentUserSteps {
    Page page;
    UserMangmentUserPage userMangmentUserPage;
        public NeoseUserManagmentUserSteps() {
            page = BaseTest.getPageInstance();
            this.userMangmentUserPage = new UserMangmentUserPage(page);
        }

    @Then("I should see the User Management option and click on it")
    public void i_should_see_the_user_management_option_and_click_on_it() {
        userMangmentUserPage.clickOnUserMangmentTab();
    }
    @Then("I should see User submenu and click on it")
    public void i_should_see_user_submenu_and_click_on_it() {
     userMangmentUserPage.clickOnUserSubMenu();
    }
    @Then("I should see the search features with following options Date Range, Status, User Name and created By with Submit and Reset button and New User button")
    public void i_should_see_the_search_features_with_following_options_date_range_status_user_name_and_created_by_with_submit_and_reset_button_and_new_user_button() {
        userMangmentUserPage.userserchoprions();
    }
    @Then("I should see datatable with header as on User Management--User page as")
    public void i_should_see_datatable_with_header_as_on_user_management_user_page_as(io.cucumber.datatable.DataTable dataTable) {
        List<String> actual = userMangmentUserPage.UserCreatedTableHeader();
        List<String>expected = dataTable.asList();
        Assert.assertEquals(expected, actual,"Table header are mismatch");
    }

    @Then("Enter the email id as {string}")
    public void enter_the_email_id_as(String string) {
        userMangmentUserPage.seachfeatureTest(string);
    }
    @Then("Click on Serch button")
    public void click_on_serch_button() {
        userMangmentUserPage.clickonSearchButton();
    }
    @Then("I should see the searched result in datatable with the hearder")
    public void i_should_see_the_searched_result_in_datatable_with_the_hearder() {
        List<String> actual = userMangmentUserPage.UserCreatedTableHeader();
        ExtentManager.getTest().info("header are present"+actual);
    }
    @When("I search with email id as {string}")
    public void i_search_with_email_id_as(String string) {
        userMangmentUserPage.seachfeatureTest(string);
        userMangmentUserPage.clickonSearchButton();
    }
    @Then("Click on Action dropdown")
    public void click_on_action_dropdown() {
        userMangmentUserPage.actionButtonOptions();
    }
    @Then("We should able to see options as")
    public void we_should_able_to_see_options_as(io.cucumber.datatable.DataTable dataTable) {
        userMangmentUserPage.actionButtonMenuOptions();
    }
    @Then("Click on View Details option")
    public void click_on_view_details_option() {
            userMangmentUserPage.clickonVIewDetailsofActionButton();

    }
    @Then("I should see the fields with buttons are")
    public void i_should_see_filds_with_non_editable_and_with_only_close_button(DataTable dataTable) {
        List <String> actual = userMangmentUserPage.buttonAvailableInactionOption();
        List<String> expected = dataTable.asList();
        Assert.assertEquals(actual,expected,"Button are mismatch");
    }@Then("Click on Edit Details option")
    public void click_on_edit_details_option() {
        userMangmentUserPage.clickOnEditButtonOfActionButton();
    }
}
