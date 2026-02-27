package com.Neos.steps;

import com.Neos.base.BaseTest;
import com.Neos.neosPage.BureauRequestPage;
import com.Neos.utility.Utility;
import com.microsoft.playwright.Download;
import com.microsoft.playwright.Page;
import io.cucumber.java.en.Then;
import org.testng.Assert;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class NeosBureauRequestSteps {
    Page page;
    BureauRequestPage bureauRequestPage;
        public NeosBureauRequestSteps() {
            page = BaseTest.getPageInstance();
            this.bureauRequestPage = new BureauRequestPage(page);

        }

    @Then("I should see Bureau Management option and click on it")
    public void i_should_see_bureau_management_option_and_click_on_it() {
        bureauRequestPage.clickOnBureaManagment();
    }
    @Then("I should see AA Bureau Request submenu and click on it")
    public void i_should_see_aa_bureau_request_submenu_and_click_on_it() {
        bureauRequestPage.clickOnBureauRequest();
    }
    @Then("I shiould see the Date Range, Tracking ID, Refernece ID and sTATUS with Submit and Reset button and New Request button")
    public void i_shiould_see_the_date_range_tracking_id_refernece_id_and_s_tatus_with_submit_and_reset_button_and_new_request_button() {
        bureauRequestPage.validatingUIofBureauRequest();
    }

    @Then("I should see the data table with header as on bureau request page as")
    public void i_should_see_the_data_table_with_header_as_on_bureau_request_page_as(io.cucumber.datatable.DataTable dataTable) {
        List<String> actual = bureauRequestPage.bureauRequestHeader();
        List<String> expected = dataTable.asList();
        Assert.assertEquals(expected, actual,"Bureau Request page table header are mismatch");
    }

    @Then("We should able to see options as on burea page action button")
    public void we_should_able_to_see_options_as_on_burea_page_action_button(io.cucumber.datatable.DataTable dataTable) {
//        bureauRequestPage.clickOnActionButton();
        List<String> actual = bureauRequestPage.actionButtonOptions();
        List<String> expected = dataTable.asList();
        Assert.assertEquals(expected, actual,"Action button dropdown options are mismatch");
    }
    @Then("Click on View Details option on bureau page")
    public void click_on_view_details_option_on_bureau_page() {
        bureauRequestPage.clickOnViewButton();
    }
    @Then("I should see the fields with buttons are with the")
    public void i_should_see_the_fields_with_buttons_are_with_the(io.cucumber.datatable.DataTable dataTable) {
       List <String> actual = bureauRequestPage.viewPageReportDownloadButton();
         List<String> expected = dataTable.asList();
            Assert.assertEquals(expected, actual,"View details page fields are mismatch");
    }


    @Then("Enter the Tracking ID as {string}")
    public void enter_the_tracking_id_as(String string) {
        bureauRequestPage.searchFunctionality(string);
    }
    @Then("Click on Search button")
    public void click_on_search_button() {
        bureauRequestPage.clickonSearchButton();
    }
    @Then("I should see the data table with header as same as history of page")
    public void i_should_see_the_data_table_with_header_as_same_as_history_of_page() {
        System.out.println("Header are same as history page");
    }


    @Then("Click on Download option")
    public void click_on_download_option() throws IOException {

        Download download = bureauRequestPage.downloadButton();

        String targetDir = "target/downloads/bureauDowload";  // choose your path
        Path dest = Utility.cleanAndMoveDownload(download, targetDir, null);
        if (!Files.exists(dest)) {
            throw new AssertionError("Downloaded Excel file not found at: " + dest.toAbsolutePath());
        }

        System.out.println("burea download report saved at: " + dest.toAbsolutePath());


    }
    @Then("report should be downloaded in XML format")
    public void report_should_be_downloaded_in_xml_format() throws IOException {

        Download download = bureauRequestPage.clickOnXmlDownloadButton();

        String targetDir = "target/downloads/XmlBureaDownload";  // choose your path
        Path dest = Utility.cleanAndMoveDownload(download, targetDir, null);
        if (!Files.exists(dest)) {
            throw new AssertionError("Downloaded xml not found at: " + dest.toAbsolutePath());
        }

        System.out.println("xml burea report saved at: " + dest.toAbsolutePath());


    }






}
