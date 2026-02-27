package com.Neos.neosPage;

import com.Neos.utility.Utility;
import com.microsoft.playwright.Page;

import java.util.Properties;

public class LoginPage {
    private Page page;
    public LoginPage(Page page) {
        this.page = page;
    }
   private String username ="input[id='username']";
   private String password ="input[id='password']";
   private String loginButton ="(//button[@type='submit'])[2]";
   private String forgotPasswordLink ="//a[text()='Forgot Password ?']";
   private String brandLogo ="//img[@alt='Brand Name']";
   private String signInHeader ="//h1[text()='Sign In']";
   private String invaldLoginMessage ="//div[text()=' Invalid username or password. ']";
   Properties prop = Utility.loadProperties();

    public void userLogin(String uName, String pwd) {
        String usernameValue = (uName == null || uName.isEmpty()) ? prop.getProperty("userName") : uName;
        String passwordValue = (pwd == null || pwd.isEmpty()) ? prop.getProperty("password") : pwd;
        page.fill(username, usernameValue);
        page.fill(password, passwordValue);
        page.click(loginButton);
    }

    public void verifyLoginPageElements() {
        page.waitForSelector(forgotPasswordLink).isVisible();
        page.waitForSelector(brandLogo).isVisible();
        page.waitForSelector(signInHeader).isVisible();
    }
    public String verifyInvalidLoginMessage() {
        page.waitForSelector(invaldLoginMessage);
        return page.locator(invaldLoginMessage).innerText().trim();
    }
    public DashboardPage postLoginwithValidCredentials() {
        page.waitForLoadState();
        return new DashboardPage(page);

    }
}
