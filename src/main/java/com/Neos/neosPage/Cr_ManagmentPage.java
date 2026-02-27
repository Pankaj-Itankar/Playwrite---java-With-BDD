package com.Neos.neosPage;

import com.Neos.utility.Utility;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.util.List;

public class Cr_ManagmentPage {
    Page page;
    public Cr_ManagmentPage(Page page){
        this.page=page;
    }
    private String sidebar="id=sidebar";
    private String crManagementLink="text=CR Management";
    private String AATab="span:has-text('Account Aggregator')";
    private String crManagmentSubMenu="//ul[@class='submenu show']//span[@class='submenu-text']";
    private String OnboardedHeared="//th[@class='d-md-table-cell']";
    private String searchBox="input[type='search']";
    private String fipTab="span:has-text('Financial Information Provider')";

    public void moveTOSidebar() {
        page.waitForSelector(sidebar).isVisible();
        page.locator(sidebar).hover();
    }
    public void clickOnCrManagementLink() {
        page.waitForSelector(crManagementLink).isVisible();
        page.click(crManagementLink);
    }
    public List<String> checkCrMangejmentSubMenuIsVisible() {
         page.waitForSelector(crManagmentSubMenu).isVisible();
         return Utility.getLocatorList(page,crManagmentSubMenu);
    }
    public void clickOnAATab() {
        page.waitForSelector(AATab).isVisible();
        page.click(AATab);
    }
    public List<String> validateOnboardedPageHeader() {
        page.waitForSelector(OnboardedHeared).isVisible();
        return Utility.getLocatorList(page,OnboardedHeared);
    }
    public void numberOFOnborder(){
        Locator row = page.locator("table tbody tr");
        int rowCount = row.count();
        System.out.println("Number of onboarded AA: " + rowCount);
    }
    public boolean searchBoxofPage(){
        page.waitForSelector(searchBox).isVisible();
        return true;
    }
    public void clickOnFIPTab() {
        page.waitForSelector(fipTab).isVisible();
        page.click(fipTab);
    }
}
