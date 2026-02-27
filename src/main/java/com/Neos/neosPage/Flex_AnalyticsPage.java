package com.Neos.neosPage;

import com.Neos.utility.Utility;
import com.microsoft.playwright.Page;

import java.util.List;

public class Flex_AnalyticsPage {
    Page page;
    public Flex_AnalyticsPage(Page page){
        this.page=page;
    }
    private String flexAnalyticsTabHeader="//table[@class='table table-striped']//th[@_ngcontent-ng-c2808788555]";
    private String flexAnalyticsTab = "//li[a//span[normalize-space()='Flex Analytics']]";
    private String datePicker ="//mat-label[normalize-space()='Date Range']";
    private String statusDropDown ="//mat-label[normalize-space()='Status']";
    private String createdByDropDown ="//mat-label[normalize-space()='Created By']";
    private String pdfsearchTrackingID ="//input[@formcontrolname='trackingId']";

    public void clickOnFlexAnalyticsTab() {
        page.waitForSelector(flexAnalyticsTab).isVisible();
        page.click(flexAnalyticsTab);
    }
    public List<String> getFlexAnalyticsTabHeader() {
        page.waitForSelector(flexAnalyticsTabHeader).isVisible();
        return Utility.getLocatorList(page,flexAnalyticsTabHeader);
    }
    public void clickOnDatePicker() {
        page.waitForSelector(datePicker).isVisible();
//        page.click(datePicker);
    }
    public void clickOnStatusDropDown() {
        page.waitForSelector(statusDropDown).isVisible();
        page.click(statusDropDown);
    }
    public  void clickOnCreatedByDropDown() {
        page.waitForSelector(createdByDropDown).isVisible();
        page.click(createdByDropDown);
    }
     public void clickOnTrackingIdField() {
        page.waitForSelector(pdfsearchTrackingID).isVisible();
        page.click(pdfsearchTrackingID);
    }

}
