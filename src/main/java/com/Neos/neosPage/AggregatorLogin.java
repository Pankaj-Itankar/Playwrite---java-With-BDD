package com.Neos.neosPage;

import com.Neos.reporting.ExtentManager;
import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.options.WaitForSelectorState;

public class AggregatorLogin {
    private final Page page;

    private static final String LOGIN_IFRAME = "iframe.iframe-content";      // or "#iframeElement"
    private static final String FORGOT_PIN_CSS = "a.link-text-sm";
    private String phoneNumberPopulated = "//input[@type='tel']";
    private String pinEnter ="input[inputmode='numeric']";
    private String loginButton="button:has-text(' Login ')";

    private String aaMoreAcount ="text =  View more ";
    private String checkBoxofAccount ="//mat-checkbox";
    private String approvedAccount="//button[@id='consent_approval_redirect_btn']";
    private String confirmApproval="button[type='submit']";



    public AggregatorLogin(Page page) {
        this.page = page;
    }
    public String getNewWindowPageTitle() {
        return page.title();
    }
    public void populateNumberPresent(){
        page.locator(LOGIN_IFRAME).waitFor();
        System.out.println("phone frame");
        page.frameLocator(LOGIN_IFRAME).locator(phoneNumberPopulated).waitFor();
//
        }

    public void forgetPinLink() {
        System.out.println("Currently on: " + page.url());
        page.frameLocator(LOGIN_IFRAME).locator(FORGOT_PIN_CSS).waitFor();
//
//        Locator iframe = page.locator(LOGIN_IFRAME);
//        iframe.waitFor(new Locator.WaitForOptions()
//                .setState(WaitForSelectorState.VISIBLE));
//        Locator forgotPinLink = page
//                .frameLocator(LOGIN_IFRAME)
//                .locator(FORGOT_PIN_CSS);
//
//        System.out.println("Forgot PIN count: " + forgotPinLink.count());

        // 3) Wait for the link to be visible and click
//        forgotPinLink.waitFor();
        System.out.println("Forgot PIN visible");

//        forgotPinLink
//                .first()
//                .waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
//        forgotPinLink.first().click();

    }
    public void enterPin(String pin) {
       Locator pinInputs = page.frameLocator(LOGIN_IFRAME).locator(pinEnter);
//        pinInputs.waitFor();
        System.out.println("pin frame");

        int count = pinInputs.count();
        System.out.println("PIN inputs found: " + count);
        int length = Math.min(pin.length(), count);

        for (int i = 0; i < length; i++) {
            String digit = String.valueOf(pin.charAt(i));
            Locator current = pinInputs.nth(i);

            // either fill or type – choose one
//            current.fill(digit);// option 1
             current.type(digit);  // option 2, more "user-like"
//            page.pause();
        }

//        page.frameLocator(LOGIN_IFRAME).locator(pinEnter).pressSequentially(pin);
    }
    public void clickLoginButton() {
        page.frameLocator(LOGIN_IFRAME).locator(loginButton).waitFor();
        System.out.println("login button frame");
        page.frameLocator(LOGIN_IFRAME).locator(loginButton).click();
    }
    public void clickonVierMore(){
        page.frameLocator(LOGIN_IFRAME).locator(aaMoreAcount).waitFor();
        page.frameLocator(LOGIN_IFRAME).locator(aaMoreAcount).click();
        System.out.println("more button frame");
    }
    public void uncheckAllaccountAnsSelectedOne(){
//        page.frameLocator(LOGIN_IFRAME).locator(checkBoxofAccount).waitFor();
       Locator viewMore = page.frameLocator(LOGIN_IFRAME).locator(checkBoxofAccount);
       int count =viewMore.count();
//       int length = Math.min(count, count);
        System.out.println("total account present on Arregrator are"+count);
        for(int i=1;i<count;i++){
            System.out.println("account number"+i);
            viewMore.nth(i).click();
            page.pause();
        }

    }

    public void clickOnConfirmApproval() {
        page.frameLocator(LOGIN_IFRAME).locator(confirmApproval).waitFor();
        page.frameLocator(LOGIN_IFRAME).locator(confirmApproval).click();
    }
    public void clickApprovedButton(){
        page.frameLocator(LOGIN_IFRAME).locator(approvedAccount).waitFor();
        page.frameLocator(LOGIN_IFRAME).locator(approvedAccount).click();
    }
    public Page getPage() {
        return page;
    }

}