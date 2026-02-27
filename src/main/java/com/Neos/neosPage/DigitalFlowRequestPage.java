package com.Neos.neosPage;

import com.Neos.utility.Utility;
import com.microsoft.playwright.Page;

import java.util.List;

public class DigitalFlowRequestPage {
    Page page;
    public DigitalFlowRequestPage(Page page) {
        this.page = page;
    }
    private String digitalFlowTab="//li[a//span[normalize-space()='Digital Flow']]";
    private String digitalFlowRequestTab="//li[a//span[normalize-space()='Digital Flow Requests']]";
    private String moveonMainframe="[role='main']";
    private String dateRangePicker="//mat-label[normalize-space()='Date Range']";
    private String trackingIDSearchBox="//input[@formcontrolname='trackingId']";
    private String flowType="//mat-select[@formcontrolname='flowType']";
    private String flowTypeOptions="//mat-option[@role='option']";
    private String searchButton="//button[@type='submit'][@class='btn btn-default']";
    private String resetButton="//button[@type='button'][@class='btn btn-default']";
    private String digitalFlowRequestTableHeader="//table[@class='table table-striped']//th";
    private String newRequestButton="//button[@class='btn btn-outline-inverse width-150 action-button']";

    public void clickOnDigitalFlowTab() {
        page.waitForSelector(digitalFlowTab).isVisible();
        page.click(digitalFlowTab);
    }
    public void clickOnDigitalFlowRequestTab() {
        page.waitForSelector(digitalFlowRequestTab).isVisible();
        page.click(digitalFlowRequestTab);
        page.waitForSelector(moveonMainframe).isVisible();
        page.hover(moveonMainframe);
    }
    public void validatingUIOfDigitalFlowRequest() {
        page.waitForSelector(dateRangePicker).isVisible();
        page.waitForSelector(trackingIDSearchBox).isVisible();
        page.waitForSelector(flowType).isVisible();
        page.waitForSelector(searchButton).isVisible();
        page.waitForSelector(resetButton).isVisible();
        page.waitForSelector(newRequestButton).isVisible();
    }
    public void clickOnFlowType() {
        page.waitForSelector(flowType).isVisible();
        page.click(flowType);
    }
    public List<String> flowTypeOptions() {
        page.waitForSelector(flowTypeOptions).isVisible();
        return Utility.getLocatorList(page,flowTypeOptions);
    }
    public void clickOnSearchButton() {
        page.waitForSelector(searchButton).isVisible();
        page.click(searchButton);
    }
    public void searchFunctionality(String trackingID) {
        page.waitForSelector(trackingIDSearchBox).isVisible();
        page.fill(trackingIDSearchBox,trackingID);
        clickOnSearchButton();
    }
    public List<String> digitalFlowRequestTableHeader() {
        page.waitForSelector(digitalFlowRequestTableHeader).isVisible();
        return Utility.getLocatorList(page, digitalFlowRequestTableHeader);
    }
}
