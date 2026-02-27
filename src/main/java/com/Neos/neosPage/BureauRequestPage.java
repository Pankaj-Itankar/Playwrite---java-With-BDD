package com.Neos.neosPage;

import com.Neos.utility.Utility;
import com.microsoft.playwright.Download;
import com.microsoft.playwright.Page;

import java.util.List;

public class BureauRequestPage {
    Page page;
    public BureauRequestPage(Page page){
        this.page=page;
    }
    private String bureauManagmetTab="//li[a//span[normalize-space()='Bureau Management']]";
    private String bureauRequestsubMenu ="//li[a//span[normalize-space()='Bureau Request']]";
    private String moveonMainframe="[role='main']";
    private String trakingIDSearchBox="//input[@formcontrolname='trackingId']";
    private String referenceIDSearchBox="//input[@formcontrolname='requestId']";
    private String searchButton="//button[@type='submit'][@class='btn btn-default']";
    private String resetButton="//button[@type='button'][@class='btn btn-default']";
    private String newRequestButton="//button[@class='btn btn-outline-inverse width-150 action-button']";
    private String bureauRequestTableHeader="//table[@class='table table-striped']//th";
    private String actionButton="(//button[@data-toggle='dropdown'])[1]";
    private String daterangePicker="//mat-label[normalize-space()='Date Range']";
    private String actionButtonOption="//div[@class='dropdown-menu show']//a";
    private String ckickOnViewButton="(//div[@class='dropdown-menu show']//a[@class='dropdown-item'])[1]";
    private String clickOnDownloadButton="(//div[@class='dropdown-menu show']//a[@class='dropdown-item'])[2]";
    private String xmlDownloadButton="(//i[@class='fa fa-download'])[1]";
    private String htmlDownloadButton="(//i[@class='fa fa-download'])[2]";
    private String onviewPageDownloadButton="(//i[@class='fa fa-download'])";


    public void clickOnBureaManagment(){
        page.waitForSelector(bureauManagmetTab);
        page.click(bureauManagmetTab);
    }
    public void clickOnBureauRequest(){
        page.waitForSelector(bureauRequestsubMenu);
        page.click(bureauRequestsubMenu);
        page.waitForSelector(moveonMainframe);
        page.click(moveonMainframe);
    }
    public void validatingUIofBureauRequest(){
        page.waitForSelector(daterangePicker);
        page.waitForSelector(trakingIDSearchBox);
        page.waitForSelector(referenceIDSearchBox);
        page.waitForSelector(searchButton);
        page.waitForSelector(resetButton);
        page.waitForSelector(newRequestButton);
    }
    public List<String> bureauRequestHeader(){
        page.waitForSelector(bureauRequestTableHeader);
        return Utility.getLocatorList(page, bureauRequestTableHeader);
    }
    public void searchFunctionality(String string){
        page.waitForSelector(trakingIDSearchBox);
        page.fill(trakingIDSearchBox,string);

    }
    public void clickonSearchButton(){
        page.waitForSelector(searchButton);
        page.click(searchButton);
    }
    public void clickOnActionButton(){
        page.waitForSelector(actionButton);
        page.click(actionButton);
    }
    public List<String> actionButtonOptions() {
        page.waitForSelector(actionButtonOption);
        return Utility.getLocatorList(page, actionButtonOption);
    }
    public void clickOnViewButton(){
        page.waitForSelector(ckickOnViewButton);
        page.click(ckickOnViewButton);
    }
    public Download downloadButton() {
        Download download = page.waitForDownload(() -> {
            page.click(clickOnDownloadButton);
        });

        System.out.println("Downloaded file (suggested): " + download.suggestedFilename());
        return download;

    }
    public Download clickOnXmlDownloadButton() {
        Download download = page.waitForDownload(() -> {
            page.click(xmlDownloadButton);
        });

        System.out.println("Downloaded file (suggested): " + download.suggestedFilename());
        return download;

    }
    public Download clickOnHtmlDownloadButton(){
        Download download = page.waitForDownload(() -> {
            page.click(htmlDownloadButton);
        });

        System.out.println("Downloaded file (suggested): " + download.suggestedFilename());
        return download;

    }
    public List<String> viewPageReportDownloadButton(){
        page.waitForSelector(onviewPageDownloadButton);
        return  Utility.getLocatorList(page, onviewPageDownloadButton);
    }




}
