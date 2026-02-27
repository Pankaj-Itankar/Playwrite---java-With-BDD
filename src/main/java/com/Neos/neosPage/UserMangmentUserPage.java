package com.Neos.neosPage;

import com.Neos.utility.Utility;
import com.microsoft.playwright.Page;

import java.util.List;

public class UserMangmentUserPage {
    Page page;
    public UserMangmentUserPage(Page page){
        this.page=page;
    }
    private String userMangmentTab = "//li[a//span[normalize-space()='User Management']]";
    private String userSubMenu="//li[a//span[normalize-space()='User']]";
    private String moveonMainframe="[role='main']";
    private String daterangePicker="//mat-label[normalize-space()='Date Range']";
    private String firstnameSearchBox="//input[@formcontrolname='name']";
    private String emailSearchBox="//input[@formcontrolname='email']";
    private String filterByDropdown ="//mat-select[@formcontrolname='searchCriteria']";
    private String searchButton="//button[@type='submit'][@class='btn btn-default']";
    private String resetButton="//button[@type='button'][@class='btn btn-default']";
    private String userCreatedTableHeader="//th[@class='d-md-table-cell']";
    private String addUserButton="//button[@class='btn btn-outline-inverse width-150 action-button']";
    private String newUserFirstName="//input[@formcontrolname='firstName']";
    private String newUserLastName="//input[@formcontrolname='lastName']";
    private String newUserEmail="//input[@formcontrolname='email']";
    private String userLevelDropdown="//mat-select[@formcontrolname='userLevel']";
    private String userlevelOptions="//mat-option[@role='option']";
    private String newUserPrivilegeDropdown="//mat-select[@id='mat-select-43']";
    private String newUserLanguageDropdown="//mat-select[@id='mat-select-44']";
    private String newUserStatusDropdown="//mat-select[@id='mat-select-45']";
    private String submitNewUserButton="(//button[@mat-ripple-loader-class-name='mat-mdc-button-ripple'])[1]";
    private String closeNewUserbutton="(//button[@mat-ripple-loader-class-name='mat-mdc-button-ripple'])[2]";
    private String historyUserActionButton="(//button[@data-toggle='dropdown'])[1]";
    private String acutionButtonMenu ="//div[@class='dropdown-menu show']//a";
    private String userViewdetails ="(//div[@class='dropdown-menu show']//a)[1]";
    private String userEditButton ="(//div[@class='dropdown-menu show']//a)[2]";
    private String actionButtonoptionsViewOrEdit ="//span[@class='mdc-button__label']";

    public void clickOnUserMangmentTab() {
        page.waitForSelector(userMangmentTab).isVisible();
        page.click(userMangmentTab);
    }
    public void clickOnUserSubMenu() {
        page.waitForSelector(userSubMenu).isVisible();
        page.click(userSubMenu);
        page.waitForSelector(moveonMainframe).isVisible();
        page.hover(moveonMainframe);
    }
    public void userserchoprions(){
        page.waitForSelector(daterangePicker).isVisible();
        page.waitForSelector(firstnameSearchBox).isVisible();
        page.waitForSelector(emailSearchBox).isVisible();
        page.waitForSelector(filterByDropdown).isVisible();
        page.waitForSelector(searchButton).isVisible();
        page.waitForSelector(resetButton).isVisible();
    }
    public List<String> UserCreatedTableHeader() {
        page.waitForSelector(userCreatedTableHeader).isVisible();
        return Utility.getLocatorList(page,userCreatedTableHeader);
    }

    public void seachfeatureTest(String emailid) {
        page.waitForSelector(emailSearchBox).isVisible();
        page.fill(emailSearchBox, emailid);
    }
    public void clickonSearchButton(){
        page.waitForSelector(searchButton).isVisible();
        page.click(searchButton);
    }
    public void actionButtonOptions() {
        page.waitForSelector(historyUserActionButton).isVisible();
        page.click(historyUserActionButton);
        page.waitForSelector(acutionButtonMenu).isVisible();
    }
    public List<String> actionButtonMenuOptions() {
        page.waitForSelector(acutionButtonMenu).isVisible();
        return Utility.getLocatorList(page,acutionButtonMenu);
    }
    public void clickonVIewDetailsofActionButton() {
//        page.waitForSelector(historyUserActionButton).isVisible();
//        page.click(historyUserActionButton);
        page.waitForSelector(userViewdetails).isVisible();
        page.click(userViewdetails);
        page.waitForSelector(actionButtonoptionsViewOrEdit).isVisible();
    }
    public void clickOnEditButtonOfActionButton() {
//        page.waitForSelector(historyUserActionButton).isVisible();
//        page.click(historyUserActionButton);
        page.waitForSelector(userEditButton).isVisible();
        page.click(userEditButton);
        page.waitForSelector(actionButtonoptionsViewOrEdit).isVisible();
    }
    public List<String> buttonAvailableInactionOption(){
        page.waitForSelector(actionButtonoptionsViewOrEdit).isVisible();
        return Utility.getLocatorList(page,actionButtonoptionsViewOrEdit);
    }




}
