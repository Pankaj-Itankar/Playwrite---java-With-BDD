Feature: Consent submenu with raising consent in Neos
  Background:
    Given I navigate to the Neos login page
    When I login to Neos with username and password
    Then I should see the dashboard page
    When I do mouseover on vertical sidebar
    Then I should see the Digital Flow option and click on it
    Then I should see Digital Flow Request and click on it

    Scenario: Check UI of Digital Flow Request page
      Then I should see the fields as Date Range, Tracking Id and Flow Type with Submit and Reset button and New Request button
      Then I should see the data table with header as on Digital Flow Request page as
        |Tracking Id|
        |Flow Type|
        |Created By|
        |Action|

      Scenario: Check Search Functionality of Digital Flow Request page
        Then I should see the fields as Date Range, Tracking Id and Flow Type with Submit and Reset button and New Request button
        Then Enter the Tracking ID as "Testing"
        Then Click on Search button
        Then I should see the data table with header as same as history of page

        Scenario: Test Flow Type dropdown options
          Then I should see the Flow Type dropdown and click on it
          Then I should see the options in Flow Type dropdown as
            | AA + PDF|
            | AA|
            | PDF|
