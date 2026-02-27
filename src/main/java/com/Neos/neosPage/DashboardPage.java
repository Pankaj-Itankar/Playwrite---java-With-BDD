package com.Neos.neosPage;

import com.Neos.utility.Utility;
import com.microsoft.playwright.Page;
import io.cucumber.datatable.DataTable;

import java.util.List;

public class DashboardPage {
    Page page;
    public DashboardPage(Page page) {
        this.page = page;
    }
    private String overViewTab ="//button[contains(text(),'Overview')]";
    private String tabList ="//div[@class='tabs-list']//button";
    private String matricsGridSection ="//div[@class='metrics-grid']";
    private String matricsGridItems ="//div[@class='metrics-grid']//div[@class='metric-header']";
    private String dashboardDatePickerSection ="//div[@class='date-range-picker']";
    private String lastmontButtonOfDatePicker ="(//button[@class='nav-btn'])[1]";
    private String datePickerFirstDateLocator ="//div[contains(@class,'calendar-day')][contains(@data-date,'%s')]";
    private String datePickerLastDateLocator ="//div[contains(@class,'calendar-day')][contains(@data-date,'%s')]";
    private String matircGridItemValue="//div[@class='metric-value']";
    private String matricGridItemPercentageChange="//div[@class='metric-trend']";
    private String OverViewGraphsSection="//div[@class='chart-header']";
    private String consentbutton = "button:has-text(' Consents ')";
    private String ConsentCards ="//div[@class='flex items-center justify-between space-y-0 pb-2']";
    private String creationTrendGraph="h3:has-text('Consent Creation Trend')";
    private String AAwiseDistributorGraph="h3:has-text('AA-wise Consent Distribution')";
    private String consentCardValue ="//div[@class='text-2xl font-bold text-slate-900']";
    private String ConsentCardPercentageChange ="//div[@class='progress-container flex-1 mr-2']";
    private String dashboardFIRequestsButton ="//button[contains(text(),'FI Requests')]";
    private String dashboardFIRequestCards ="//h3[@class='text-sm font-medium text-slate-600']";
    private String FIRequestCardValue ="//div[@class='text-2xl font-bold text-slate-900']";
    private String FIRequestCardPercentageChange ="//span[@class='text-xs text-slate-500 ml-2']";
    private String FIRequestCreationTrendGraph="h3:has-text('FI Request Trend (Last 7 Days)')";
    private String FiRequestFailureReasonGraph="h3:has-text('Common Failure Reasons')";
    private String dashboardFIDataButton ="//button[contains(text(),'FI Data')]";
    private String dashboardFIDataCards ="//h3[@class='text-sm font-medium text-slate-600']";
    private String FIDataCardValue ="//div[@class='text-2xl font-bold text-slate-900']";
    private String FIDataCardPercentageChange ="//span[@class='text-xs text-slate-500 ml-2']";
    private String FIDataFetchTrendGraph ="h3:has-text('FI Data Fetch Trend')";
    private String FIDataCommonFailureReasonsGraph ="h3:has-text('Common Failure Reasons')";
    private String dashboardAnalyticsButton ="//button[contains(text(),'Analytics')]";
    private String dashboardAnalyticsCards ="//h3[@class='text-sm font-medium text-slate-600']";
    private String AnalyticsCardValue ="//div[@class='text-2xl font-bold text-slate-900']";
    private String AnalyticsCardPercentageChange ="//span[@class='text-xs text-slate-500 ml-2']";
    private String AnalyticsAAwiseDistributionGraph ="h3:has-text('Analytics Processing Trend')";
    private String AnalyticsTopAAgraph ="h3:has-text('Error Types')";

    public boolean overViewTabIsVisible() {

        return page.waitForSelector(overViewTab).isVisible();
    }
    public List tabListValiadtion() {
        page.waitForSelector(overViewTab);
        return Utility.getLocatorList(page,tabList);
    }
    public boolean matricsGridSectionIsVisible() {

        return page.waitForSelector(matricsGridSection).isVisible();
    }
    public List matricsGridSectionValiadtion() {
        page.waitForSelector(matricsGridItems);
        return Utility.getLocatorList(page,matricsGridItems);
    }
    public boolean matricsGridItemValueValiadtion() {
        return page.waitForSelector(matircGridItemValue).isVisible();

    }
    public boolean matricsGridItemPercentageChangeValiadtion() {
       return page.waitForSelector(matricGridItemPercentageChange).isVisible();
    }

    public boolean overViewGraphsSectionIsVisible() {
        return page.waitForSelector(OverViewGraphsSection).isVisible();
    }
    public void datePickerVisible() {
        page.waitForSelector(dashboardDatePickerSection).isVisible();
    }
    public void selectDateRangeFromDatePicker() {
        Utility.selectDateRange(page,dashboardDatePickerSection,lastmontButtonOfDatePicker,datePickerFirstDateLocator,datePickerLastDateLocator);
    }

    public void consetButtonClick() {
        page.waitForSelector(consentbutton).click();
    }
    public List consentCardsValiadtion(){
        page.waitForSelector(ConsentCards);
       return Utility.getLocatorList(page,ConsentCards);
    }
    public boolean consentCardValueValiadtion(){
        page.waitForSelector(consentCardValue).isVisible();
        page.waitForSelector(ConsentCardPercentageChange).isVisible();

        return  true;
    }
    public boolean consentPageGraphValidation(){
         page.waitForSelector(creationTrendGraph).isVisible();
        page.waitForSelector(AAwiseDistributorGraph).isVisible();
        return true;

    }

    public void fiRequestButtonClick() {
        page.waitForSelector(dashboardFIRequestsButton).click();
    }
    public List fiRequestCardsValiadtion(){
        page.waitForSelector(dashboardFIRequestCards);
        return Utility.getLocatorList(page,dashboardFIRequestCards);
    }
    public boolean fiRequestCardValueValiadtion(){
        page.waitForSelector(FIRequestCardValue).isVisible();
        page.waitForSelector(FIRequestCardPercentageChange).isVisible();
        return  true;
    }
    public boolean fiRequestPageGrpaphValidation(){
        page.waitForSelector(FIRequestCreationTrendGraph).isVisible();
        page.waitForSelector(FiRequestFailureReasonGraph).isVisible();
        return true;

    }
    public void fiDataButtonClick() {
        page.waitForSelector(dashboardFIDataButton).click();
    }
    public List fiDataCardsValiadtion() {
        page.waitForSelector(dashboardFIDataCards);
        return Utility.getLocatorList(page, dashboardFIDataCards);
    }
    public boolean fiDataCardValueValiadtion(){
        page.waitForSelector(FIDataCardValue).isVisible();
        page.waitForSelector(FIDataCardPercentageChange).isVisible();
        return  true;
    }
    public boolean fiDataPageGraphValidation() {
        page.waitForSelector(FIDataFetchTrendGraph).isVisible();
        page.waitForSelector(FIDataCommonFailureReasonsGraph).isVisible();
        return true;
    }
    public void analyticsButtonClick() {
        page.waitForSelector(dashboardAnalyticsButton).click();
    }
    public List analyticsCardsValiadtion() {
        page.waitForSelector(dashboardAnalyticsCards);
        return Utility.getLocatorList(page, dashboardAnalyticsCards);
    }
    public boolean analyticsCardValueValiadtion() {
        page.waitForSelector(AnalyticsCardValue).isVisible();
        page.waitForSelector(AnalyticsCardPercentageChange).isVisible();
        return true;
    }
    public boolean analyticsPageGraphValidation() {
        page.waitForSelector(AnalyticsAAwiseDistributionGraph).isVisible();
        page.waitForSelector(AnalyticsTopAAgraph).isVisible();
        return true;
    }

}

