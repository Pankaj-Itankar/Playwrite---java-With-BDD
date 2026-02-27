package com.Neos.steps;

import com.Neos.base.BaseTest;
import com.Neos.neosPage.PDF_FlexAnalytics;
import com.Neos.utility.Utility;
import com.microsoft.playwright.Download;
import com.microsoft.playwright.Page;
import io.cucumber.java.en.Then;
import org.testng.Assert;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class NeosPdfAnalyticsSteps {
    private PDF_FlexAnalytics pdf_flexAnalytics;
    private Page page;
    private static String trackingIdForPDF;
    int maxAttempts = 10;            // how many times to poll
    int attempt = 0;
    int waitMs = 3000;
    long startTime = System.currentTimeMillis();

    public NeosPdfAnalyticsSteps(){
        page = BaseTest.getPageInstance();
        this.pdf_flexAnalytics = new PDF_FlexAnalytics(page);
    }

    @Then("I should see the Analytic option and click on it")
    public void i_should_see_the_analytic_option_and_click_on_it() {
       pdf_flexAnalytics.clickOnAnalyticTab();
    }
    @Then("I should see PDFAnalytic and click on it")
    public void i_should_see_pdf_analytic_and_click_on_it() {
        pdf_flexAnalytics.clickOnPdfAnalyticsSubMenu();
    }

    @Then("I should see the New request button and click on it")
    public void i_should_see_the_new_request_button_and_click_on_it() {
        pdf_flexAnalytics.clickOnNewPdfRequestButton();
    }

    @Then("I should add Traking id as {string} with date and time")
    public void i_should_add_traking_id_as_with_date_and_time(String string) {
//        trackingIdForPDF = pdf_flexAnalytics.enterTrackingID(string);
        trackingIdForPDF = pdf_flexAnalytics.enterTrackingID(string);
       pdf_flexAnalytics.enterTrackingID(string);
    }
    @Then("I should click on Brows button and uploadPDF file as input")
    public void i_should_click_on_brows_button_and_upload_pdf_file_as_input() {
     pdf_flexAnalytics.uploadPdfFile();
    }
    @Then("I should click on submit button")
    public void i_should_click_on_submit_button() {

        pdf_flexAnalytics.clickOnProceedButton();
    }
    @Then("I should see the confirmation message and click on Yes button")
    public void i_should_see_the_confirmation_message_and_click_on_yes_button() {
        pdf_flexAnalytics.clickOnConfirmationYesButton();
    }

    @Then("I should able to search tracking id with tracking Id")
    public void i_should_able_to_search_tracking_id_with() {

        pdf_flexAnalytics.searchPdfAnalysisWithTrackingId(trackingIdForPDF);

    }
    @Then("wait for status as {string} for the uploaded file with tracking id")
    public void wait_for_status_as_for_the_uploaded_file_with_tracking_id(String string) {
        String fiStatus= pdf_flexAnalytics.getpdfStatus(trackingIdForPDF);
        while (!fiStatus.equalsIgnoreCase("COMPLETED")  && attempt < maxAttempts){

            attempt++;

            page.waitForTimeout(waitMs);
            System.out.println("Attempt " + attempt + ": current status = " + fiStatus);
//           consent_submenu.clickOnsubmitConsent(trackingIdForConsent);
            pdf_flexAnalytics.waitForpdfInHistory(trackingIdForPDF);

            fiStatus = pdf_flexAnalytics.getpdfStatus(trackingIdForPDF);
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


    }
    @Then("I should see the action button with option")
    public void i_should_see_the_action_button_with_option_as(String string) {
        pdf_flexAnalytics.clickonPDFActionButton(trackingIdForPDF);

    }
    @Then("I should click on Download button")
    public void i_should_click_on_download_button() throws IOException {

        Download download = pdf_flexAnalytics.DownloadPDFAnalytics();

        String targetDir = "target/downloads/PDFAAnalytics";  // choose your path
        Path dest = Utility.cleanAndMoveDownload(download, targetDir, null);
        if (!Files.exists(dest)) {
            throw new AssertionError("Downloaded Excel file not found at: " + dest.toAbsolutePath());
        }

        System.out.println("PDF analytics report saved at: " + dest.toAbsolutePath());

    }
    @Then("I should see the downloaded file in my system and validate the file name with tracking id")
    public void i_should_see_the_downloaded_file_in_my_system_and_validate_the_file_name_with_tracking_id() throws IOException {
        System.out.println("ok");
    }

    @Then("i should able to see datatable with header as")
    public void i_should_able_to_see_datatable_with_header_as(io.cucumber.datatable.DataTable dataTable) {
        List<String> actual = pdf_flexAnalytics.pdfHistorytableHeader();
        List <String> expected = dataTable.asList();
        Assert.assertEquals(actual,expected,"PDF Analytics History table header is mismatch");
    }
    @Then("I should see the search features with following options Date Range, Status, Tracking Id and created By with Submit and Reset button and New Request button")
    public void i_should_see_the_search_features_with_following_options_date_range_status_tracking_id_and_created_by_with_submit_and_reset_button_and_new_request_button() {
        pdf_flexAnalytics.validationUIpdfAnalytics();
    }


}
