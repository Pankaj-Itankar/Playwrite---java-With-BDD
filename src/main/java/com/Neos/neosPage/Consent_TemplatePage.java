package com.Neos.neosPage;

import com.Neos.base.BaseTest;
import com.Neos.utility.Utility;
import com.microsoft.playwright.Page;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;


public class Consent_TemplatePage {
    Page page;
    public Consent_TemplatePage(Page page){

        this.page=page;
    }
//    private  String sideBarMenu = "app-sidebar[id='sidebar']";
    private String consentManagementMenu="text=Consent Management";
    private String consentTemplateSubMenu="text=Consent Template";
    private String createConsentTemplateButton="//button[@class='btn btn-outline-inverse width-150 action-button']";
    private String AddedConsentHeader="//th[@class='d-md-table-cell']";
    private String consentManagementSubMenu="//ul[@class='submenu show']//span[@class='submenu-text']";
    private  String consentTemplateName = "//input[@formcontrolname='name']";
    private String consentTemplateDiscription="//input[@formcontrolname='description']";
    private String consentTemplateCode="//input[@formcontrolname='code']";
    private String redirectionUrl="//input[@formcontrolname='redirectionUrl']";
    private String consentDetatilsPannel ="//mat-expansion-panel[@formarrayname='consentTemplate']";
    private String AnalyticRunMode = "text= Analytics Run Mode ";
    private String AnalyticModeAutomatic= "//mat-option[@value='AUTOMATIC']";
    private String AnalyticModeManual ="//mat-option[@value='MANUAL']";
    private String dataRedinessMode = "text = Data Readiness Mode ";
    private String executionTimeOut = "//mat-select[@formcontrolname='executionTimeout']";
    private String dropdownValues ="mat-option .mdc-list-item__primary-text";
    private String sahamatiTemplateCodeDropdown ="//mat-select[@formcontrolname='sahamatiTemplateCode']";
    private String submitTemplateButton="//button[@mat-ripple-loader-class-name='mat-mdc-button-ripple'][1]";
    private String confirmationYesTemplatesubmit = "//button[@class='swal2-confirm swal2-styled']";


    public void clickOnConsentManagementMenu() {
        page.waitForSelector(consentManagementMenu).isVisible();
        page.click(consentManagementMenu);
    }
    public List<String> validateConsentManagementSubMenu() {
        page.waitForSelector(consentManagementSubMenu).isVisible();
        return Utility.getLocatorList(page,consentManagementSubMenu);
    }
    public void clickOnConsentTemplateSubMenu() {
        page.waitForSelector(consentTemplateSubMenu).isVisible();
        page.click(consentTemplateSubMenu);
        page.waitForSelector("[role='main']").isVisible();
        page.hover("[role='main']");

    }
    public List<String> checkHeaderOfAddedConsent(){
        page.waitForSelector(AddedConsentHeader).isVisible();
       return Utility.getLocatorList(page,AddedConsentHeader);
    }
    public boolean addTemplateButton(){
         page.waitForSelector(createConsentTemplateButton).isVisible();
         return true;
    }
    public void clickOnAddButton(){
        page.waitForSelector(createConsentTemplateButton).click();
    }
    public void newConsentPageLoaded(){
        page.waitForSelector(consentTemplateCode).isVisible();
    }
    public void consetNameAsAutomaticByAutomation(String locator){
        page.waitForSelector(consentTemplateName).isVisible();
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMddyyyyHHmm");
//        String time =  LocalDateTime.now().format(formatter);
         String name = "AutomationAutomatic"+Utility.textWithDateandTime();
        page.fill(locator,name);
    }
    public void consetNameAsManualByAutomation(String locator){
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMddyyyyHHmm");
//        String time =  LocalDateTime.now().format(formatter);
        page.fill(locator,"AutomationManual"+Utility.textWithDateandTime());
    }
    public void fillingConsenttemplateCodeForautomatic(){
        page.waitForSelector(consentTemplateCode).isVisible();
        this.consetNameAsAutomaticByAutomation(consentTemplateCode);
    }
    public void fillingConsenttemplateNameForautomatic(){
        page.waitForSelector(consentTemplateName).isVisible();
        this.consetNameAsAutomaticByAutomation(consentTemplateName);
    }
    public void fillingConsenttemplateNameForManual(){
        page.waitForSelector(consentTemplateName).isVisible();
        this.consetNameAsManualByAutomation(consentTemplateName);
    }
    public void fillingConsenttemplateCodeFormanual(){
        page.waitForSelector(consentTemplateCode).isVisible();
        this.consetNameAsManualByAutomation(consentTemplateCode);
    }
    public void fillingConsenttemplateDiscription(String discription){
        page.fill(consentTemplateDiscription,discription);
    }
    public void fillRedirectionUrl(String url){
        page.waitForSelector(redirectionUrl).isVisible();
        page.fill(redirectionUrl,url);
    }
    public void clickOnconsentDetatilsPannel(){
        page.waitForSelector(consentDetatilsPannel).isVisible();
        page.click(consentDetatilsPannel);
    }

    public void validateAnalyticModeOption(){
        page.waitForSelector(AnalyticRunMode).isVisible();
    }
    public void clickOnAnalyticModeAutomatic(){
        page.waitForSelector(AnalyticRunMode).isVisible();
        page.click(AnalyticRunMode);
        page.waitForSelector(AnalyticModeAutomatic).isVisible();
        page.click(AnalyticModeAutomatic);
    }
    public void clickOnAnalyticModeManual(){
        page.waitForSelector(AnalyticRunMode).isVisible();
        page.click(AnalyticRunMode);
        page.waitForSelector(AnalyticModeManual).isVisible();
        page.click(AnalyticModeManual);
    }
    public boolean dataRedinessAndExecutionTimeDropdown(){
        page.waitForSelector(dataRedinessMode).isVisible();
        page.waitForSelector(executionTimeOut).isVisible();
        return true;
    }
    public List<String> validationDataredinessOption(){
        page.waitForSelector(dataRedinessMode).isVisible();
        page.click(dataRedinessMode);
        page.waitForSelector(dropdownValues).isVisible();
        return Utility.getLocatorList(page,dropdownValues);
    }
    public List<String> validationExecutionTimeOption(){
        page.waitForSelector(executionTimeOut).isVisible();
        page.click(executionTimeOut);
        return Utility.getLocatorList(page,dropdownValues);
    }
    public void selectingDataRedinessOption(String option){
        page.waitForSelector(dropdownValues).isVisible();
        BaseTest.selectValueFromDropdown(dropdownValues,option);
    }
    public void selectingExecutionTimeOption(String option){
        page.waitForSelector(dropdownValues).isVisible();
        BaseTest.selectValueFromDropdown(dropdownValues,option);
    }
    public List<String> validationSamatiTemplate()
    {
        page.waitForSelector(sahamatiTemplateCodeDropdown).isVisible();
        page.click(sahamatiTemplateCodeDropdown);
        return Utility.getLocatorList(page,dropdownValues);
    }
    public void selectValueFromSamatiTemplate(String samatiTemplateCode){
        page.waitForSelector(dropdownValues).isVisible();
        BaseTest.selectValueFromDropdown(dropdownValues,samatiTemplateCode);
    }
    public void submitbuttonClicked(){
        page.waitForSelector(submitTemplateButton).isVisible();
        if (!page.isDisabled(submitTemplateButton)) {
            page.click(submitTemplateButton);
        }
        else  {
            System.out.println("unable to create template");
        }
    }
    public void confirmationYesTempateSubmition(){
        page.waitForSelector(confirmationYesTemplatesubmit);
        page.click(confirmationYesTemplatesubmit);
    }
}
