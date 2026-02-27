package com.Neos.steps;

import com.Neos.base.BaseTest;
import com.Neos.neosPage.UserManagementPrivilegePage;
import com.microsoft.playwright.Page;
import io.cucumber.java.en.Then;
import org.testng.Assert;

import java.util.List;

public class NeoseUserManagmentPrevilageSteps {
    private Page page;
    UserManagementPrivilegePage userManagementPrivilegePage;
        public NeoseUserManagmentPrevilageSteps() {
           page= BaseTest.getPageInstance();
            this.userManagementPrivilegePage = new UserManagementPrivilegePage(page);
        }

    @Then("I should see Privilage submenu and click on it")
    public void i_should_see_privilage_submenu_and_click_on_it() {
       userManagementPrivilegePage.clickOnPrivilageSubMenu();
    }
    @Then("I should see the option as data range,name and filterBy with submit and reset button")
    public void i_should_see_the_option_as_data_range_name_and_filter_by_with_submit_and_reset_button() {
        userManagementPrivilegePage.privilageSearchOptions();
    }
    @Then("I should see the data table with header on User Management--Privilege page as")
    public void i_should_see_the_data_table_with_header_on_user_management_privilege_page_as(io.cucumber.datatable.DataTable dataTable) {
        List<String > actual = userManagementPrivilegePage.historyPrivilageTableHeader();
        List<String> expected = dataTable.asList();
        Assert.assertEquals(actual,expected,"User Management Privilege page table header are mismatch");
    }
    @Then("I should able to see Add Privilage button")
    public void i_should_able_to_see_add_privilage_button() {
        userManagementPrivilegePage.addPriviilageButtonIsVisible();
    }

    @Then("I should see the Add Privilage button and click on it")
    public void i_should_see_the_add_privilage_button_and_click_on_it() {
        userManagementPrivilegePage.clickOnAddPrivilageButton();
    }
    @Then("I should see the fields as Name, Description and status")
    public void i_should_see_the_fields_as_name_description_and_status() {
        userManagementPrivilegePage.addNewPrivilageDetails();
    }
//    @Then("I should see the Submit and cancel button")
//    public void i_should_see_the_submit_and_cancel_button() {
//        // Write code here that turns the phrase above into concrete actions
//        throw new io.cucumber.java.PendingException();
//    }
    @Then("I should able to see main feature as below")
    public void i_should_able_to_see_main_feature_as_below(io.cucumber.datatable.DataTable dataTable) {
        List<String> actual = userManagementPrivilegePage.newPrivilageHeadingFeature();
        List<String> expected = dataTable.asList();
        Assert.assertEquals(actual,expected,"Main feature are mismatch");
    }

    @Then("I should enter the name as {string}")
    public void i_should_enter_the_name_as(String string) {
        userManagementPrivilegePage.enterSerchName(string);
    }
    @Then("I should click on search button")
    public void i_should_click_on_search_button() {
        userManagementPrivilegePage.clickOnSearchButton();
    }
    @Then("I should see the searched result in datatable with the header")
    public void i_should_see_the_searched_result_in_datatable_with_the_header() {
       System.out.println("hi ok");
    }




}
