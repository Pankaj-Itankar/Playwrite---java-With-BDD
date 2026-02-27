Feature: Dashboard page validation
  Background:
    Given I navigate to the Neos login page
    When I login to Neos with username and password
    Then I should see the dashboard page

    Scenario: validating OverView dashboard page
      When By default OverView Page is visible
      Then I should see the dashboard elements
        | Overview    |
        | Consents    |
        | FI Requests |
        | FI Data     |
        | Analytics   |
  Scenario: Working of Date Picker on OverView  page
    Then I should see the DatePicker section
    And I should able to select date range of Last Month


  Scenario: Validate dashboard summary cards on overview page
    Then I should see the summary cards for:
      | Total Users     |
      | Active Users    |
      | Total Consents  |
      | PDF Uploads     |

  Scenario: Validate values percentage and graph in summary cards on OverView page
        Then I should see value of cards Total Users, Active Users, Total Consents, PDF Uploads
        And I should see the percentage cards Total Users, Active Users, Total Consents, PDF Uploads
  And User Activity Trend and User Status Distribution graphs are visible on OverView page

  Scenario: Validating Dashboard consent page
    When I click on Consents button
    Then I should see the Consent cards on Consent page for:
      | CREATED |
      | ACTIVE  |
      | PENDING |
      | EXPIRED |
      | REVOKED |
    And I should see the values and percentage of cards for Consent cards
  And I should see the Consent Creation Trend And AA-wise Consent Distribution graph on Consent page

  Scenario: validating Dashboard FI Requests page
    When I click on FI Requests button
    Then I should see the FI Requests cards on FI Requests page for:
      | Total FI Requests |
      | Success Rate      |
      | Failed Requests   |
    And I should see the values and percentage of cards for FI Requests cards
    And I should see the FI Request Trend And Common Failure Reasons graph on FI Requests

    Scenario: Validation of Dashboard FI Data page
      When I click on FI Data button
      Then I should see the FI Data cards on FI Data page for:
        | Total Data Requests |
        | Successful Fetches  |
        | Empty Responses     |
        | Failed Requests     |
      And  I should see values and percentage of cards for FI Data cards
      And I should see FI Data Fetch Trend and Common Failure Reasons graph on FI Data page
      Scenario: validation of Dashboard Analytics page
        When I click on Analytics button
        Then I should see the Analytics cards on Analytics page for:
          | Analytics Triggered |
          | Success Rate        |
          | Failed Analytics    |
        And I should see values and percentage of cards for Analytics cards
        And I should see Reports Generated Trend and Report Type Distribution graph on Analytics page