Feature: Consent submenu with raising consent in Neos
  Background:
    Given I navigate to the Neos login page
    When I login to Neos with username and password
    Then I should see the dashboard page
    When I do mouseover on vertical sidebar
    Then I should see the User Management option and click on it
    Then I should see User submenu and click on it

    Scenario: User Management--User page UI validation
      Then I should see the search features with following options Date Range, Status, User Name and created By with Submit and Reset button and New User button
      Then I should see datatable with header as on User Management--User page as
        |First NAME|
        |Last Name|
        |User Level|
        |Privilege|
        |CREATED BY|
        |LAST UPDATED BY|
      |DETAILS        |
      |ACTION         |

      Scenario: check search Functionality on User Management--User page
        Then I should see the search features with following options Date Range, Status, User Name and created By with Submit and Reset button and New User button
        Then Enter the email id as "p.itankar@crif.com"
        Then Click on Serch button
        Then I should see the searched result in datatable with the hearder

        Scenario: validation of viewdetails in action button
          When I search with email id as "p.itankar@crif.com"
          Then Click on Action dropdown
          Then We should able to see options as
          |View Details|
          |Edit Details|
            Then Click on View Details option
#            Then I should see filds with non editable and buttons are
#          | Close|


            Scenario: validation of Edit details in action button
              When I search with email id as "p.itankar@crif.com"
                Then Click on Action dropdown
                Then We should able to see options as
                  |View Details|
                  |Edit Details|
                Then Click on Edit Details option
#                Then I should see filds with editable and buttons are
#              | Submit|
#              | Close |
