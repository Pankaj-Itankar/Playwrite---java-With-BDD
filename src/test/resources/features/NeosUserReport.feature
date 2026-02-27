Feature: Consent submenu with raising consent in Neos
  Background:
    Given I navigate to the Neos login page
    When I login to Neos with username and password
    Then I should see the dashboard page
    When I do mouseover on vertical sidebar
    Then I should see the Reports option and click on it
    Then I should see Usage Reports submenu and click on it

    Scenario: validating the UI of Usage Report page
      Then I should see the fields as Date Range, Report Type with Submit and Reset button and New Request button
      Then I should see the data table with header as on Usage report page as
        |Report ID|
        |Report Type|
        |Created By|
        |Status|
        |Action|
      Scenario: Search Functionality of Usage Report page
        Then I should see the fields as Date Range, Report Type with Submit and Reset button and New Request button
        Then Enter the Report ID as "cf2b2c45-6518-41ac-b1c4-1018fcc7bdb9"
        Then Click on Search button
        Then I should see the data table with header as same as history of page

      Scenario: Validating Report Type dropdown options
        Then I should see the Report Type dropdown and click on it
        Then I should see the options in Report Type dropdown as
          | User Usage Report|
          | Consent Report|
          | Data Request Summary Report|
        | Data Request Detailed Report|
        | Analytics Report            |
        | Bureau Report               |
        | ITR Analytics Report        |
