package com.Neos.neosPage;

import com.Neos.utility.Utility;
import com.microsoft.playwright.Page;

import java.util.List;

public class ConfigurationPage {
    Page page;
    public ConfigurationPage(Page page) {
        this.page = page;
    }
    private String configurationTab ="//li[a//span[normalize-space()='Configuration']]";
    private String aaOnboardMenu ="//li[a//span[normalize-space()='Event Notification']]";
    private String moveonMainframe="[role='main']";
    private String searchBox="//input[@placeholder='Search by Code']";
    private String addButton="//button[@class='btn btn-outline-inverse width-150 action-button']";
    private String tableHeader="//th[@class='d-md-table-cell']";
    private String historyPageActionButton="(//div[@class='btn-group dropdown mr-3'])[1]";
    private String actionButtonMenu="//div[@x-placement='bottom-start']//a[@class='dropdown-item']";
    private String encryptDecriptSubmenu="//li[a//span[normalize-space()='Encryption Decryption']]";
    private String encryptionFram="//div[@class='card-body']//h2[normalize-space()='Encrypt :']";
    private String decriptionFram="//div[@class='card-body']//h2[normalize-space()='Decrypt :']";
    private String bureuSettingSubmenu="//li[a//span[normalize-space()='Bureau Settings']]";
    private String bureuUserID="//input[@formcontrolname='userId']";
    private String bureuPassword="//input[@formcontrolname='userKey']";
    private String bureaucustomerID="//input[@formcontrolname='memberId']";
    private String bureaucustomerName="//input[@formcontrolname='subMemberId']";
    private String bureuSubmitButton="//button[@class='btn btn-default width-150 mb-3 mr-3']";

    public void clickOnConfigurationTab() {
    page.waitForSelector(configurationTab).isVisible();
    page.click(configurationTab);
    }
    public void clickOnEventNotificationSubMenu() {
        page.waitForSelector(aaOnboardMenu).isVisible();
        page.click(aaOnboardMenu);
        page.waitForSelector(moveonMainframe).isVisible();
        page.hover(moveonMainframe);
    }
    public boolean searchBoxIsVisible() {
        page.waitForSelector(searchBox).isVisible();
        return true;
    }
    public void addButtonIsVisible() {
        page.waitForSelector(addButton).isVisible();
    }

    public List<String> getTableHeaderOfEventNotification() {
        page.waitForSelector(tableHeader).isVisible();
        return Utility.getLocatorList(page,tableHeader);
    }
    public void actionButtonIsVisible() {
        page.waitForSelector(historyPageActionButton).isVisible();

    }
    public List<String> getActionButtonMenu() {
        page.waitForSelector(historyPageActionButton).isVisible();
        page.click(historyPageActionButton);
        page.waitForSelector(actionButtonMenu).isVisible();
        return Utility.getLocatorList(page,actionButtonMenu);
    }
    public void clickOnEncryptDecriptSubMenu() {
        page.waitForSelector(encryptDecriptSubmenu).isVisible();
        page.click(encryptDecriptSubmenu);
        page.waitForSelector(moveonMainframe).isVisible();
        page.hover(moveonMainframe);
    }
    public boolean encryptionDecriptionFrameIsVisible() {
        page.waitForSelector(encryptionFram).isVisible();
        page.waitForSelector(decriptionFram).isVisible();
        return true;
    }
    public void clickOnBureauSettingSubMenu() {
        page.waitForSelector(bureuSettingSubmenu).isVisible();
        page.click(bureuSettingSubmenu);
        page.waitForSelector(moveonMainframe).isVisible();
        page.hover(moveonMainframe);
    }
    public void bureauSettingFieldsIsVisible() {
        page.waitForSelector(bureuUserID).isVisible();
        page.waitForSelector(bureuPassword).isVisible();
        page.waitForSelector(bureaucustomerID).isVisible();
        page.waitForSelector(bureaucustomerName).isVisible();
        page.waitForSelector(bureuSubmitButton).isVisible();
    }



}
