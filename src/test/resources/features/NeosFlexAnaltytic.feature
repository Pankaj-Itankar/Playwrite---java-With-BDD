Feature: Consent submenu with raising consent in Neos
  Background:
    Given I navigate to the Neos login page
    When I login to Neos with username and password
    Then I should see the dashboard page
    When I do mouseover on vertical sidebar
    Then I should see the Analytic option and click on it
    Then I should see Flex Analytic and click on it

    Scenario: Validation of Flex Anlylitics UI
      Then i should able to see datatable with header as on flex analytic page as
        |Tracking Id|
        |Mode|
        |VUA ID|
        |Created By|
        |Status|
      |Action|

      Then I should see the search features with following options Date Range, Status, Tracking Id and created By with Submit and Reset button and New Request button

      Scenario: Checking accessibility of search features on Flex Analytic page
        Then I should see the search features with following options Date Range, Status, Tracking Id and created By with Submit and Reset button and New Request button
        Then Ishould able to click on date range filed
        Then I should able to select status
        Then I should able to enter tracking id in tracking id field
        Then I should able to enter created by name in created by field