Feature: Consent submenu with raising consent in Neos
  Background:
    Given I navigate to the Neos login page
    When I login to Neos with username and password
    Then I should see the dashboard page
    When I do mouseover on vertical sidebar
    Then I should see Bureau Management option and click on it
    Then I should see AA Bureau Request submenu and click on it

    Scenario: Validating Bureau Bureau Request page UI
      Then I shiould see the Date Range, Tracking ID, Refernece ID and sTATUS with Submit and Reset button and New Request button
      Then I should see the data table with header as on bureau request page as
        |Tracking Id|
        |URN - Report ID|
        |Bureau|
        |Product Version|
        |Status|
        |Created By|
      |Action    |

      Scenario: Testing Search Functionality on Bureau Request page
        Then I shiould see the Date Range, Tracking ID, Refernece ID and sTATUS with Submit and Reset button and New Request button
        Then Enter the Tracking ID as "Testing123"
        Then Click on Search button
        Then I should see the data table with header as same as history of page

        Scenario: Check Action Button behavour
          Then Enter the Tracking ID as "Testing123"
          Then Click on Search button
          Then Click on Action dropdown
          Then We should able to see options as on burea page action button
            | View Details |
            | Download     |

          Scenario: Check View Details option in Action button
            Then Enter the Tracking ID as "Testing123"
            Then Click on Search button
            Then Click on Action dropdown
            Then Click on View Details option on bureau page
            Then I should see the fields with buttons are with the
              | XML|
            | HTML|


            Scenario: Check Download option in Action button
              Then Enter the Tracking ID as "Testing123"
              Then Click on Search button
              Then Click on Action dropdown
              Then Click on Download option
#              Then report should be downloaded in XML format

