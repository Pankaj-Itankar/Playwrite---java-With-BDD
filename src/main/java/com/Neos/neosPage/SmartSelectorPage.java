package com.Neos.neosPage;

import com.Neos.base.BaseTest;
import com.Neos.utility.Utility;
import com.microsoft.playwright.Page;

import java.util.List;

public class SmartSelectorPage {
    Page page;
    public SmartSelectorPage(Page page) {
        this.page = page;
    }
    private String AAManagmentTab ="//li[a//span[normalize-space()='AA Management']]";
    private String smartSlectorSubMenu ="//li[a//span[normalize-space()='Smart Selector']]";
    private String moveonMainframe="[role='main']";
    private String tableHeader="//th[@class='d-md-table-cell']";
    private String managePriorityButton="//span[@class='mr-3']";
    private String searchBox ="//input[@placeholder='Search by Name']";
    private String addSelectorButton ="//button[@class='btn btn-outline-inverse width-150 action-button']";
    private String historyPageActionButton="(//div[@class='btn-group dropdown mr-3'])[1]";
    private String actionButtonMenu ="//div[@x-placement='bottom-start']//a[@class='dropdown-item']";
    private String addSelectorName="[formcontrolname='name']";
    private String addSelectorAccontAgrregrator="[formcontrolname='accountAggregator']";
    private String addSelectorStatus="[formcontrolname='status']";
    private String addSelectorDescription="[formcontrolname='description']";
    private String addSelectorRuleButton="(//button[@class='btn mb-3 text-bold q-button'])[1]";
    private String addSelectorRuleSet="(//button[@class='btn mb-3 text-bold q-button'])[2]";
    private String addselectorSubmitButton="(//button[@class='btn btn-default width-150 mb-3 mr-3'])[1]";
    private String addSelectorClearButton="(//button[@class='btn btn-default width-150 mb-3 mr-3'])[2]";
    private String addSelectorCloseButton="(//button[@class='btn btn-default width-150 mb-3 mr-3'])[3]";

    public void clickonSmartsectorSubMenu(){
        page.waitForSelector(smartSlectorSubMenu).isVisible();
        page.click(smartSlectorSubMenu);
        page.waitForSelector(moveonMainframe).isVisible();
        page.hover(moveonMainframe);
    }
     public List<String> getTableHeaderOfSmartSelector(){
         page.waitForSelector(tableHeader).isVisible();
         return Utility.getLocatorList(page,tableHeader);
     }
     public void visiblityOfMangePriority() {
         page.waitForSelector(managePriorityButton).isVisible();
     }
     public boolean searchBoxIsVisible() {
         page.waitForSelector(searchBox).isVisible();
         return true;
     }
     public void addselectorIsVisible() {
            page.waitForSelector(addSelectorButton).isVisible();
     }
     public void clickOnAddSelectorButton() {
         page.waitForSelector(addSelectorButton).isVisible();
         page.click(addSelectorButton);
     }
        public List<String> actionButtonMenu() {
        page.waitForSelector(historyPageActionButton).click();
            page.waitForSelector(actionButtonMenu).isVisible();
            return Utility.getLocatorList(page,actionButtonMenu);
        }
        public void addSlectorUI(){
        page.waitForSelector(addSelectorName).isVisible();
            page.waitForSelector(addSelectorAccontAgrregrator).isVisible();
            page.waitForSelector(addSelectorStatus).isVisible();
            page.waitForSelector(addSelectorDescription).isVisible();


        }
        public void addSelectorRuleButton(){
            page.waitForSelector(addSelectorRuleButton).isVisible();
            page.waitForSelector(addSelectorRuleSet).isVisible();
        }
        public void addSelectorDecisionButton(){
            page.waitForSelector(addselectorSubmitButton).isVisible();
            page.waitForSelector(addSelectorClearButton).isVisible();
            page.waitForSelector(addSelectorCloseButton).isVisible();
        }


}
