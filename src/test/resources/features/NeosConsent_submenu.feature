Feature: Consent submenu with raising consent in Neos
  Background:
    Given I navigate to the Neos login page
    When I login to Neos with username and password
    Then I should see the dashboard page
    When I do mouseover on vertical sidebar
    Then I should see the Consent Management option and click on it
    Then I should see Consent submenu and click on it

    Scenario: Validation of UI for Consent Management Consent submenu
      Then I should see the Search features with following options Date Range, Tracking Id and Filter By with Submit and Reset button and Create consent button
      Then I should see the data table with
      | Tracking Id|
      |Account Aggregator|
      |Template          |
      |Created By        |
      |Consent Status    |
      |Fi Status         |
      |Action            |
  Scenario: Creating new Consent
    Then click on Create consent button
    Then we Should able to see the TackingId, template Name and Mobile number with mandatory fileds
    Then fill the traking id as By "automation" withdatetime
    Then select the template name as "AutomationAutomatic020920261213"
    Then enter the mobile number with input as "9423388907"
    Then select the account Aggregrator as "CRIF CONNECT PRIVATE LIMITED (@crif)"
    And Click on submit button
    Then Click on Yes button for the confirmation of submit

    Scenario: Doing FI fetch steps for raised consent
      When Consent raised sucessfull it should be appearedon consent History page
      And consent status should be as "PENDING"
      Then click on the action dropdownButton
      Then we should able to see two options as
      |View Details|
      |Get Redirection Url|
      Then click on option as "Get Redirection Url"
      Then Redirection Url pop should be appeare with textbox having link and the oprions as
      |Copy|
      |Redirect|
      |Resend Sms|
      Then Click on Redirct button
      Then Agrecator page should be redirect with the autopoulatednumber as per input on consent
      Then enter the Pin of Aggregrator
      Then enter the click on login button
      Then We should get all accounts which are linked to the number
      Then Unselect all and select only one which we want to proceed
      Then click on approved button
      Then we should get then  pin verification post enterng pin click on confitm button
      Then page should be redirected as per tempalte redirection URL
      Then Goto Page of neose
      Then click on the close button of redirection Url Popup

      Scenario: View the consent details post completed
        Then Consent status should be as "ACTIVE"
        And check FI status if its pending click on reset button until its as completed
        Then click on the action Button post FI status as completed
        Then we should see option as "View Details" only and click on it
        Then We should able to see the raised overview details with the
        | Tracking Id|
        |Account Aggregator|
        |Template Name     |
        |Mobile No         |
        |Vuaid             |
        |PAN               |
        |Email Id          |
        And We should able to see the consent details with the tabs
        | Request |
        | Accounts|
        | AA Analytics|
        | Timeline    |
        Then Check Accounts button working
        Then check AA Analytcs dashboard present with lastRefresh Details
        And we should able to see the oprions for download Aanlytics and download for
      | Excel |
      | JSON |
        Then download the AA Analytics report in excel
        And download json format analytics report
        Then we should able to see the details of Timeline






