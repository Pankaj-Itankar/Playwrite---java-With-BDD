Feature: CR management in Neos
  Background:
    Given I navigate to the Neos login page
    When I login to Neos with username and password
    Then I should see the dashboard page

    Scenario: validation of Account Aggregator's are onborded
      When I do mouseover on vertical sidebar
      Then I should see the CR Management option and click on it
      And Post click on CR Management I should see below options
        | Account Aggregator             |
        | Financial Information Provider |
      And while click on Account Aggregator to validate page.
      Then I should see the list of onboarded Account Aggregators with details
        | AA Name |
        | AA ID   |
        | VUA     |
      And I should see the Search Box with as "Search by AA Name".
      And validate How much aggregators are onboarded in the list.

    Scenario: validation of Financial Information Provider's are onborded
      When I do mouseover on vertical sidebar
      Then I should see the CR Management option and click on it
        And Post click on CR Management I should see below options
            | Account Aggregator             |
            | Financial Information Provider |
        And while click on Financial Information Provider to validate page.
      And I should see the list of onborded Financial Information Provider with details
        | FIP Name         |
        | FIP Id           |
        | FI Account Types |
        | Identifiers      |
        And I should see the Search Box with as "Search by FIP Name".
        And validate How much Financial Information Provider are onboarded in the list.