package com.Neos.neosPage;

import com.Neos.utility.Utility;
import com.microsoft.playwright.Page;

import java.util.List;

public class ReportsUsageReportsPage {
    Page page;
    public  ReportsUsageReportsPage(Page page) {
        this.page=page;
    }
        private String reportsTab="//li[a//span[normalize-space()='Reports']]";
        private String usageReportSubMenu="//li[a//span[normalize-space()='Usage Reports']]";
        private String usageReportHeader="//table[@class='table table-striped']//th";
        private String dateRangePicker="//mat-label[normalize-space()='Date Range']";
        private String reportIDSearchBox="//input[@formcontrolname='reportId']";
        private String searchButton="//button[@type='submit'][@class='btn btn-default']";
        private String resetButton="//button[@type='button'][@class='btn btn-default']";
        private String newRequestButton="//button[@class='btn btn-outline-inverse width-150 action-button']";
        private String reportTypeDropDown="//mat-select[@formcontrolname='reportType']";
        private String reportTypeOptions="//mat-option[@role='option']";
        private String mainFrameOfUsageReport="[role='main']";

        public void clickOnReportsTab() {
            page.waitForSelector(reportsTab).isVisible();
            page.click(reportsTab);
        }
        public void clickOnUsageReportSubMenu() {
            page.waitForSelector(usageReportSubMenu).isVisible();
            page.click(usageReportSubMenu);
            page.waitForSelector(mainFrameOfUsageReport).isVisible();
            page.hover(mainFrameOfUsageReport);
        }
        public void validatingUIOfUsageReport() {
            page.waitForSelector(dateRangePicker).isVisible();
            page.waitForSelector(reportIDSearchBox).isVisible();
            page.waitForSelector(searchButton).isVisible();
            page.waitForSelector(resetButton).isVisible();
            page.waitForSelector(newRequestButton).isVisible();
            page.waitForSelector(reportTypeDropDown).isVisible();
        }
        public void clickOnReportTypeDropDown() {
            page.waitForSelector(reportTypeDropDown).isVisible();
            page.click(reportTypeDropDown);
        }
        public List<String> reportTypeOptions() {
            page.waitForSelector(reportTypeOptions).isVisible();
            return Utility.getLocatorList(page,reportTypeOptions);
        }
        public void SerchFunctionality(String reportID) {
            page.waitForSelector(reportIDSearchBox).isVisible();
            page.fill(reportIDSearchBox,reportID);
            page.click(searchButton);
        }
            public List<String> usageReportHeader() {
                page.waitForSelector(usageReportHeader).isVisible();
                return Utility.getLocatorList(page, usageReportHeader);
            }

}
