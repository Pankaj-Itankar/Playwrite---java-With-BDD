Feature: Consent submenu with raising consent in Neos
  Background:
    Given I navigate to the Neos login page
    When I login to Neos with username and password
    Then I should see the dashboard page
    When I do mouseover on vertical sidebar
    Then I should see the AA Management option and click on it
    Then I should see the option as Smart Selector and click on it

    Scenario: validation of UI for Smart Selector
      Then I should see button Add Selector button, Search by name, manage priority button on Smart Selector page
      Then I should see the data table with header on Smart Selector page
      |Name|
      |Account Aggregator|
      |Description|
      |Created By|
      |Updated By|
      |Status|
      |Action|

      Scenario: validation of Add Selector button UI
        Then I should see the Add Selector button and click on it
        Then I should see the fields as Name, Account Aggregator, status and Description Fields        Then x
        And I should see the rule and rulset button
        And I should see the Submit, clear and cancel button
