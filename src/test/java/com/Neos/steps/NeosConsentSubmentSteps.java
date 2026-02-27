package com.Neos.steps;

import com.Neos.base.BaseTest;
import com.Neos.neosPage.AggregatorLogin;
import com.Neos.neosPage.Consent_submenu;
import com.Neos.reporting.ExtentManager;
import com.Neos.utility.Utility;
import com.microsoft.playwright.Download;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.*;
import org.testng.Assert;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class NeosConsentSubmentSteps {
    private Consent_submenu consent_submenu;
    private AggregatorLogin aggregatorPage;
    private Page page;
    private static String trackingIdForConsent;
    public NeosConsentSubmentSteps(){
        page = BaseTest.getPageInstance();
        this.consent_submenu = new Consent_submenu(page);
    }

    @Then("I should see Consent submenu and click on it")
    public void i_should_see_consent_submenu_and_click_on_it() {
        consent_submenu.clickOn_consent_submenu();
        ExtentManager.getTest().info("Consent_submenu clicked");
    }
    @Then("I should see the Search features with following options Date Range, Tracking Id and Filter By with Submit and Reset button and Create consent button")
    public void i_should_see_the_search_features_with_following_options_date_range_tracking_id_and_filter_by_with_submit_and_reset_button() {
        Assert.assertTrue(consent_submenu.consenthistoryUI());
    }
    @Then("I should see the data table with")
    public void i_should_see_the_data_table_with(DataTable dataTable) {
       List<String> actual= consent_submenu.validateHeaderOfraisedCosnent();
       List<String> expected= dataTable.asList();
       Assert.assertEquals(actual,expected,"consentHistory dtataTable headers are mismatch");
    }

    @Then("click on Create consent button")
    public void click_on_create_consent_button() {
       consent_submenu.clickOnCreateConsent();
    }
    @Then("we Should able to see the TackingId, template Name and Mobile number with mandatory fileds")
    public void we_should_able_to_see_the_tacking_id_template_name_and_mobile_number_with_mandatory_fileds() {
        Assert.assertTrue(consent_submenu.validtionofUINewConsentCreate());
    }

    @Then("fill the traking id as By {string} withdatetime")
    public void fill_the_traking_id_as(String string) {
        trackingIdForConsent = consent_submenu.insertTrackingID(string);
        consent_submenu.insertTrackingID(string);
    }
    @Then("select the template name as {string}")
    public void select_the_template_name_as(String string) {

        consent_submenu.selectTemplateName(string);
    }
    @Then("enter the mobile number with input as {string}")
    public void enter_the_mobile_number_with_input_as(String string) {
        consent_submenu.insertMobileNo(string);
    }
    @Then("select the account Aggregrator as {string}")
    public void select_the_account_aggregrator_as(String string) {

        consent_submenu.selectAA(string);
    }
    @Then("Click on submit button")
    public void click_on_submit_button() {
        consent_submenu.clickOnsubmitConsent();
    }
    @When("Consent raised sucessfull it should be appearedon consent History page")
    public void consent_raised_sucessfull_it_should_be_appearedon_consent_history_page() {
       consent_submenu.waitForConsentToAppearInHistory(trackingIdForConsent);
    }
    @When("consent status should be as {string}")
    public void consent_status_should_be_as_pending(String string) {
       String actual= consent_submenu.getStatusForConsent(trackingIdForConsent);
        Assert.assertEquals(actual,string,"status are mismatch");
    }
    @Then("click on the action dropdownButton")
    public void click_on_the_action_dropdown_button() throws InterruptedException {
//        page.pause();
        consent_submenu.clickActionDropdownForConsent(trackingIdForConsent);
//        page.pause();
    }
    @Then("we should able to see two options as")
    public void we_should_able_to_see_two_options_as(DataTable dataTable) {
//        page.pause();
       List actual=consent_submenu.ConsentActionAvailable();
       List expected = dataTable.asList();
       Assert.assertEquals(actual,expected,"Action button are mismatch");
//       page.pause();
    }
    @Then("click on option as {string}")
    public void click_on_option_as_get_redirection_url(String sting) throws InterruptedException {
//        page.pause();
        consent_submenu.clickDropdownActionOption(sting);
    }
    @Then("Redirection Url pop should be appeare with textbox having link and the oprions as")
    public void redirection_url_pop_should_be_appeare_with_textbox_having_link_and_the_oprions_as(io.cucumber.datatable.DataTable dataTable) {
//       page.pause();
        List actual= consent_submenu.validatingRedirectionUrlPopup();
       List expected = dataTable.asList();
       Assert.assertEquals(actual,expected,"Redirection Url pop are mismatch");
//        page.pause();
    }
    @Then("Click on Redirct button")
    public void click_on_redirct_button() {
        System.out.println("Starting redirect process...");
        Page newPage = page.waitForPopup(() -> {
            consent_submenu.clickOnRedirctonPop(); // Action that triggers the popup
        });
        newPage.waitForLoadState(LoadState.NETWORKIDLE);
        this.aggregatorPage = new AggregatorLogin(newPage);
        System.out.println("Finished redirect process...");
//        this.page = newPage;
    }

    @Then("Agrecator page should be redirect with the autopoulatednumber as per input on consent")
    public void agrecator_page_should_be_redirect_with_the_autopoulatednumber_as_per_input_on_consent() {
        System.out.println("Starting agrecator page ...");
        aggregatorPage.forgetPinLink();
        aggregatorPage.populateNumberPresent();


    }
    @Then("enter the Pin of Aggregrator")
    public void enter_the_pin_of_aggregrator() {
        aggregatorPage.enterPin("123456");


    }
    @Then("enter the click on login button")
    public void enter_the_click_on_login_button() {

       aggregatorPage.clickLoginButton();
//       page.pause();
    }
    @Then("We should get all accounts which are linked to the number")
    public void we_should_get_all_accounts_which_are_linked_to_the_number() {
        aggregatorPage.clickonVierMore();

    }
    @Then("Unselect all and select only one which we want to proceed")
    public void unselect_all_and_select_only_one_which_we_want_to_proceed() {

       aggregatorPage.uncheckAllaccountAnsSelectedOne();
    }
    @Then("click on approved button")
    public void click_on_approved_button() {
        aggregatorPage.clickApprovedButton();
        ExtentManager.getTest().info("account get approver");
//        page.pause();
    }
    @Then("we should get then  pin verification post enterng pin click on confitm button")
    public void we_should_get_then_pin_verification_post_enterng_pin_click_on_confitm_button() {
        aggregatorPage.enterPin("123456");
        aggregatorPage.clickOnConfirmApproval();
        ExtentManager.getTest().info("confirm approval button clicked");
//        page.pause();
    }
    @Then("page should be redirected as per tempalte redirection URL")
    public void page_should_be_redirected_as_per_tempalte_redirection_url() {
        page.waitForLoadState();
        System.out.println("post approved redirection page title: " + page.title());
//        page.pause();
        aggregatorPage.getPage().close();
    }
    @Then("Goto Page of neose")
    public void goto_page_of_neose() {
        page.waitForLoadState();
//        page.pause();
        System.out.println("Back to Neos page title: " + page.title());
    }
    @Then("click on the close button of redirection Url Popup")
    public void click_on_the_close_button_of_redirection_url_popup() {
//        page.pause();
        consent_submenu.closeRedirctonPop();
//        page.pause();
        page.waitForLoadState();
    }
    @Then("Consent status should be as {string}")
    public void consent_status_should_be_as_active(String string) {
        String actual= consent_submenu.getStatusForConsent(trackingIdForConsent);

        while (!actual.equalsIgnoreCase(string)){
//            consent_submenu.clickOnsubmitConsent();
            page.waitForTimeout(3000);
            consent_submenu.waitForConsentToAppearInHistory(trackingIdForConsent);
            actual= consent_submenu.getStatusForConsent(trackingIdForConsent);
        }

    }
    @Then("check FI status if its pending click on reset button until its as completed")
    public void check_fi_status_if_its_pending_click_on_reset_button_until_its_as_completed() {
        String fiStatus= consent_submenu.getFIStatus(trackingIdForConsent);

        int maxAttempts = 20;            // how many times to poll
        int attempt = 0;
        int waitMs = 9000;               // 9 seconds

        long startTime = System.currentTimeMillis();

//        String fiStatus = pdf_flexAnalytics.getpdfStatus(trackingIdForPDF);

        while (!fiStatus.equalsIgnoreCase("COMPLETED") && attempt < maxAttempts) {
            attempt++;

            System.out.println("Attempt " + attempt + ": current status = " + fiStatus);

            page.waitForTimeout(waitMs);

            // if you need to wait until record is visible in history
//            pdf_flexAnalytics.waitForpdfInHistory(trackingIdForPDF);
            consent_submenu.waitForConsentToAppearInHistory(trackingIdForConsent);

            fiStatus= consent_submenu.getFIStatus(trackingIdForConsent);
        }

        long endTime = System.currentTimeMillis();
        long totalSeconds = (endTime - startTime) / 1000;

        if (fiStatus.equalsIgnoreCase("COMPLETED")) {
            System.out.println("PDF status became COMPLETED after " + attempt
                    + " attempts, total time = " + totalSeconds + " seconds.");
        } else {
            System.out.println("PDF status is still NOT COMPLETED after " + attempt
                    + " attempts, total time = " + totalSeconds + " seconds. Last status = " + fiStatus);
            // optionally fail the test
            Assert.fail("PDF status did not become COMPLETED within expected time. Last status = " + fiStatus);
        }
//
//        while (!fiStatus.equalsIgnoreCase("COMPLETED")){
//            page.waitForTimeout(9000);
////            consent_submenu.clickOnsubmitConsent(trackingIdForConsent);
//            consent_submenu.waitForConsentToAppearInHistory(trackingIdForConsent);
//
//            fiStatus= consent_submenu.getFIStatus(trackingIdForConsent);
//        }
    }

    @Then("click on the action Button post FI status as completed")
    public void click_on_the_action_button_post_fi_status_as_completed() {
       consent_submenu.getFIStatus(trackingIdForConsent);
        consent_submenu.clickActionDropdownForConsent(trackingIdForConsent);

    }
    @Then("we should see option as {string} only and click on it")
    public void we_should_see_option_as_view_only_and_click_on_it(String string) {
        List actual=consent_submenu.ConsentActionAvailable();
        System.out.println(actual);
//        Assert.assertEquals(actual,List.of("View Only"),"Action button are mismatch");
        consent_submenu.clickDropdownActionOption(string);
    }
    @Then("We should able to see the raised overview details with the")
    public void we_should_able_to_see_the_raised_overview_details_with_the(DataTable dataTable) {
        List<String> actual= consent_submenu.validateViewConsentHeader();
        List<String> expected= dataTable.asList();
        Assert.assertEquals(actual,expected,"Overview details are mismatch");
    }
    @Then("We should able to see the consent details with the tabs")
    public void we_should_able_to_see_the_consent_details_with_the_tabs(DataTable dataTable) {
      List<String> actal= consent_submenu.validateViewConstTab();
      List<String> expected= dataTable.asList();
        Assert.assertEquals(actal,expected,"Overview details are mismatch");
    }
    @Then("Check Accounts button working")
    public void check_accounts_button_working() {
        consent_submenu.clickonViewConsentAccountLink();
    }
    @Then("check AA Analytcs dashboard present with lastRefresh Details")
    public void check_aa_analytcs_dashboard_present_with_last_refresh_details() {
        consent_submenu.clickOnViewConsentAnalyticsTab();
    }
    @Then("we should able to see the oprions for download Aanlytics and download for")
    public void we_should_able_to_see_the_oprions_for_download_aanlytics_and_download_for(DataTable dataTable) {
        consent_submenu.clickOnDownloadAnalytics();
        List <String> actual= consent_submenu.validateDownloadAnalyticsOptions();
        List <String> expected= dataTable.asList();
        Assert.assertEquals(actual,expected,"Download Analytics options are mismatch");
    }
    @Then("download the AA Analytics report in excel")
    public void download_the_aa_analytics_report_in_excel() throws IOException {

        Download download = consent_submenu.DownloadExcelAnalytics();

        String targetDir = "target/downloads/EXCELAAAnalytics";  // choose your path
        Path dest = Utility.cleanAndMoveDownload(download, targetDir, null);
        if (!Files.exists(dest)) {
            throw new AssertionError("Downloaded Excel file not found at: " + dest.toAbsolutePath());
        }
        ExtentManager.getTest().info("AA Analytics Excel report downloaded successfully");

        System.out.println("AA Analytics Excel report saved at: " + dest.toAbsolutePath());

    }
    @Then("download json format analytics report")
    public void download_json_format_analytics_report() throws IOException {

        Download download = consent_submenu.DownloadJSONAnalytics();

        String targetDir = "target/downloads/JSONAAAnalytics";  // choose your path
        Path dest = Utility.cleanAndMoveDownload(download, targetDir, null);
        if (!Files.exists(dest)) {
            throw new AssertionError("Downloaded Excel file not found at: " + dest.toAbsolutePath());
        }

        System.out.println("AA Analytics Excel report saved at: " + dest.toAbsolutePath());

        consent_submenu.DownloadJSONAnalytics();
        ExtentManager.getTest().info("AA Analytics JSON report downloaded successfully");

    }
    @Then("we should able to see the details of Timeline")
    public void we_should_able_to_see_the_details_of_timeline() {
       consent_submenu.clickOnViewConsentTimelineTab();
    }


}
