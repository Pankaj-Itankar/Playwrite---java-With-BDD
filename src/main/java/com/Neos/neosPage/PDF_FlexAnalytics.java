package com.Neos.neosPage;

import com.Neos.utility.Utility;
import com.microsoft.playwright.Download;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.nio.file.Paths;
import java.util.List;

public class PDF_FlexAnalytics {
    Page page;
    public PDF_FlexAnalytics(Page page){
        this.page=page;
    }
    private String nonProtedPdfFilePath = "./src/test/resources/PDFAnalyticsInput/Non Protected.pdf";
    private String analyticTab ="//li[a//span[normalize-space()='Analytics']]";
    private String pdfAnalyticsSubMenu ="//li[a//span[normalize-space()='Pdf Analytics']]";
    private String pdfAnalyticsFrame = "app-pdf-analytics";
    private String newPdfRequestButton = "//button[@class='btn btn-outline-inverse width-150 action-button']";
    private String pdfRequestTrackingID = "[formcontrolname='trackingId']";
    private String pdfUploadFile = "[id='fileDropRef']";
    private String ProceedButton = "//button[@class='btn btn-default width-150 mb-3 mr-3'][1]";
    private String confirmationYesButton = "//button[@class='swal2-confirm swal2-styled']";
    private String pdfsearchTrackingID ="//input[@formcontrolname='trackingId']";
    private String pdfAnalyticsActionOptions = "a.dropdown-item";
    private String downloadPdfAnalyic = "(//a[contains(@class,'dropdown-item') and normalize-space()='Download'])[1]";
    private String serchPafAnayticButton ="//button[contains(@type,'submit') and contains(@class,'btn btn-default')]";
    private String lastTrackingId;
    private String resetPdfAnalyticsButton = "//button[contains(@type,'button') and contains(@class,'btn btn-default')]";
    private String tableheaderofPDFHistory ="//table[@class='table table-striped']//th[@_ngcontent-ng-c3901223191]";
    private String datePicker ="//mat-label[normalize-space()='Date Range']";
    private String statusDropDown ="//mat-label[normalize-space()='Status']";
    private String createdByDropDown ="//mat-label[normalize-space()='Created By']";



    public void clickOnAnalyticTab() {
        page.waitForSelector(analyticTab).isVisible();
        page.click(analyticTab);
    }
    public  void clickOnPdfAnalyticsSubMenu() {
        page.waitForSelector(pdfAnalyticsSubMenu).isVisible();
        page.click(pdfAnalyticsSubMenu);
        page.waitForSelector(pdfAnalyticsFrame).isVisible();
        page.hover(pdfAnalyticsFrame);
    }
    public void clickOnNewPdfRequestButton() {
        page.waitForSelector(newPdfRequestButton).isVisible();
        page.click(newPdfRequestButton);
    }
    public String enterTrackingID(String input) {

        lastTrackingId = input+Utility.textWithDateandTime();
        page.fill(pdfRequestTrackingID, lastTrackingId);
        return lastTrackingId;
    }

    public String getLastTrackingId() {
        return lastTrackingId;
    }

    public void uploadPdfFile() {
//        page.setInputFiles(pdfUploadFile, filePath);
        page.waitForSelector(pdfUploadFile).isVisible();
        page.click(pdfUploadFile);
        page.setInputFiles("input[type='file']", Paths.get(nonProtedPdfFilePath));
    }
    public void clickOnProceedButton() {
        page.waitForSelector(ProceedButton).isVisible();
        page.click(ProceedButton);
        System.out.println("Clicked on Proceed button");
    }
    public void clickOnConfirmationYesButton() {
        page.waitForSelector(confirmationYesButton).isVisible();
        page.click(confirmationYesButton);
         System.out.println("Clicked on confirmation Yes button");

    }


////
    public Locator gettPdfAnalysisrow(String trackingId){
        return page.locator("//td[(text())=' "+trackingId+" ']");
    }
    public void searchPdfAnalysisWithTrackingId(String trackingId) {

        page.waitForSelector(pdfsearchTrackingID).isVisible();
        page.fill(pdfsearchTrackingID, trackingId);
        page.click(serchPafAnayticButton);

    }
    public void waitForpdfInHistory(String trackingId) {
            page.waitForSelector(pdfsearchTrackingID);
            page.fill(pdfsearchTrackingID, trackingId);
            page.click(serchPafAnayticButton);
            Locator row = gettPdfAnalysisrow(trackingId);
            row.waitFor();
    }
    public String getpdfStatus(String trackingId) {
        Locator row = gettPdfAnalysisrow(trackingId);
        // Assuming FI status is in, say, 5th column. Adjust index as needed.
        Locator fiStatusCell = row.
                locator("(//td[text()=' "+trackingId+" ']/following-sibling::td[contains(@class,'text-center')]//span)[1]");

        return fiStatusCell.innerText().trim();
    }
    public void clickonPDFActionButton(String trackingId) {
        Locator row = gettPdfAnalysisrow(trackingId);
        // Assuming there is an Action button in the row
        Locator actionButton = row.locator("//td[text()=' "+trackingId+" ']/following-sibling::td[contains(@class,'text-center')]//button");
        actionButton.click();
        //        Thread.sleep(6000);
    }

    public Download DownloadPDFAnalytics() {
        Download download = page.waitForDownload(() -> {
            page.click(downloadPdfAnalyic);
        });

        System.out.println("Downloaded file (suggested): " + download.suggestedFilename());
        return download;

    }
    public void validationUIpdfAnalytics(){
        page.waitForSelector(datePicker).isVisible();
        page.waitForSelector(statusDropDown).isVisible();
        page.waitForSelector(createdByDropDown).isVisible();
        page.waitForSelector(resetPdfAnalyticsButton).isVisible();
//        page.waitForSelector(tableheaderofPDFHistory).isVisible();
    }
    public List<String> pdfHistorytableHeader(){
        page.waitForSelector(statusDropDown);
        return Utility.getLocatorList(page,tableheaderofPDFHistory);
    }



}
