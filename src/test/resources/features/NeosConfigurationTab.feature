Feature: Consent submenu with raising consent in Neos
  Background:
    Given I navigate to the Neos login page
    When I login to Neos with username and password
    Then I should see the dashboard page
    When I do mouseover on vertical sidebar
    Then I should see the Configuration tab option and click on it

    Scenario: Validating Event Notification tab UI
      Then I should see the Event Notification tab and click on it
      Then I should see the fields as Event Type, Description, Status and Created By and Action
      And On Envent Notification we should able to see header as
      |Code|
      |Description|
      |CREATED BY |
      |LAST UPDATED BY|
      |Status         |
      |Actions        |
      Then in Action button we should have options as
        |View Details|
        |Edit Details|

      Scenario: validating Encryption Decryption UI
        Then Click on Encryption Decryption tab
        Then I should able to see Enctiption and DIcription frame

        Scenario: validating Bureau Settings UI
            Then Click on Bureau Settings tab
            Then I should able to see the fields as UserId, Password, custtomer ID, customer Name with submit button



