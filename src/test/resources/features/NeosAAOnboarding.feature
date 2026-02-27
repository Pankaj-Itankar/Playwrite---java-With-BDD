Feature: Consent submenu with raising consent in Neos
  Background:
    Given I navigate to the Neos login page
    When I login to Neos with username and password
    Then I should see the dashboard page
    When I do mouseover on vertical sidebar
    Then I should see the AA Management option and click on it
    Then I should see AA onbording submenu and click on it
    Scenario: Validation of AA onbording UI
      Then I should see the search box with label as Search by AA name
        Then I should see the data table with header as
            |Entity ID|
            |Name|
            |Entity Handle|
            |Created By|
            |Updated By|
            |Status|
            |Action|
      Scenario: validation of UI of Onboard button
        Then I should see the Onboard button and click on it
        Then I should see filleds are like Name, Status, Redirection secrete, custom webview url, custom Base Url
        Then I shloud able to see submit and cancel button
        Then click on the close button

        Scenario: action button dropdown options
          Then I should see the action button with dropdown options as
            |View Details|
            |Edit Details|