package com.Neos.neosPage;

import com.Neos.utility.Utility;
import com.microsoft.playwright.Page;

import java.util.List;

public class AAOnboardPage {
    Page page;
    public AAOnboardPage(Page page){
        this.page=page;
    }
    private String AAManagmentTab ="//li[a//span[normalize-space()='AA Management']]";
    private String aaOnboardMenu ="//li[a//span[normalize-space()='AA Onboarding']]";
    private String searchButton ="//input[@type='search']";
    private String onboardAAbutton ="//button[@class='btn btn-outline-inverse width-150 action-button']";
    private String onboardAAHeader ="//th[@class='d-md-table-cell']";
    private String onboardedActionButto ="(//div[@class='btn-group dropdown mr-3'])[1]";
    private String actionButtonMenu = "//div[@x-placement='bottom-start']//a[@class='dropdown-item']";
    private String newonboardingName="[formcontrolname='entityId']";
    private String newOnboardingStatus= "[formcontrolname='status']";
    private String newOnboardSecreate ="[formcontrolname='redirectionSecret']";
    private String newOnboardCustomwebViewURL="[formcontrolname='customWebviewUrl']";
    private String newOnboardCustomBaseURL="[formcontrolname='customBaseUrl']";
    private String newOnboardSubmitButton="(//span[@class='mdc-button__label'])[1]";
    private String newonboardingCancleButton="(//span[@class='mdc-button__label'])[2]";
    private String moveonMainframe="[role='main']";


    public void clickonAAMangementTab(){
        page.waitForSelector(AAManagmentTab);
        page.click(AAManagmentTab);
    }
    public void clickonAAOnboardMenu(){
        page.waitForSelector(aaOnboardMenu);
        page.click(aaOnboardMenu);
        page.waitForSelector(moveonMainframe);
        page.hover(moveonMainframe);
    }
    public boolean searchButtonIsVisible() {
        page.waitForSelector(searchButton).isVisible();
        return true;
    }
    public void clickOnOnboardAAButton() {
        page.waitForSelector(onboardAAbutton).isVisible();
        page.click(onboardAAbutton);
    }
    public List<String> getOnboardAAHeader() {
        page.waitForSelector(onboardAAHeader).isVisible();
        return Utility.getLocatorList(page,onboardAAHeader);
    }
    public void clickOnOnboardedActionButton() {
        page.waitForSelector(onboardedActionButto).isVisible();
        page.click(onboardedActionButto);
    }
    public List<String> actionButtonMenu(){
        page.waitForSelector(actionButtonMenu).isVisible();
        return Utility.getLocatorList(page,actionButtonMenu);

    }
    public void uIvalidationOfNewOnboardPopup() {
        page.waitForSelector(newonboardingName).isVisible();
        page.waitForSelector(newOnboardingStatus).isVisible();
        page.waitForSelector(newOnboardSecreate).isVisible();
        page.waitForSelector(newOnboardCustomwebViewURL).isVisible();
        page.waitForSelector(newOnboardCustomBaseURL).isVisible();
        page.waitForSelector(newOnboardSubmitButton).isVisible();
        page.waitForSelector(newonboardingCancleButton).isVisible();

    }
    public void buttonOnnewOnboard(){
        page.waitForSelector(newOnboardSubmitButton).isVisible();
        page.waitForSelector(newonboardingCancleButton).isVisible();
    }
    public void newonboardingCancleButton(){
        page.waitForSelector(newonboardingCancleButton).isVisible();
        page.click(newonboardingCancleButton);
    }

}

