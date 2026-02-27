package com.Neos.steps;
import com.Neos.base.BaseTest;
import com.Neos.neosPage.LoginPage;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import org.testng.asserts.Assertion;

public class NeosLoginStep {
    private final LoginPage loginPage;
    private final Page page;

    public NeosLoginStep() {
        page = BaseTest.getPageInstance();
        this.loginPage = new LoginPage(page);
    }
    @Given("I navigate to the Neos login page")
    public void i_navigate_to_the_neos_login_page() {
//        page.navigate("https://flex-uat.crif.com/orch-web/#/");
        page.waitForLoadState();
    }
    @When("I login to Neos with username and password")
    public void i_login_to_neos_with_username_and_password() {
        loginPage.userLogin("","");
    }
    @Then("I should see an error message {string}")
    public void i_should_see_an_error_message(String expectedMessage) {
//        Assert.assertTrue( loginPage.verifyInvalidLoginMessage());
       String actualMessage = loginPage.verifyInvalidLoginMessage();
        Assert.assertEquals(actualMessage,expectedMessage);
    }
    @Then("I should see the dashboard page")
    public void i_should_see_the_dashboard_page() {
        loginPage.postLoginwithValidCredentials();
    }
    @Then("I should see the brand logo,SingnIn Header and Forgot Password link")
    public void i_should_see_the_brand_logo_singn_in_header_and_forgot_password_link() {
        loginPage.verifyLoginPageElements();
    }


    @When("I login to Neos with invalid username {string} and password {string}")
    public void iLoginToNeosWithInvalidUsernameAndPassword(String Uname, String Pwd) {
        loginPage.userLogin(Uname,Pwd);
    }
}
