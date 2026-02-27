Feature: Consent submenu with raising consent in Neos
  Background:
    Given I navigate to the Neos login page
    When I login to Neos with username and password
    Then I should see the dashboard page
    When I do mouseover on vertical sidebar
    Then I should see the User Management option and click on it
    Then I should see Privilage submenu and click on it

    Scenario: validate UI of User Management--Privilege page
      Then I should see the option as data range,name and filterBy with submit and reset button
      Then I should see the data table with header on User Management--Privilege page as
        |NAME|
        |Description|
        |CREATED BY |
        |LAST MODIFIED BY|
        |DETAILS|
      |ACTION |
      And I should able to see Add Privilage button

      Scenario: validate UI ofUser Management--Privilege--New Privilege page post click on Add Privilage button
        Then I should see the Add Privilage button and click on it
        Then I should see the fields as Name, Description and status
#        Then I should see the Submit and cancel button
        Then I should able to see main feature as below
        |Consent Management  0 / 3 features granted|
        |Configuration  0 / 3 features granted|
        |Default  0 / 1 features granted|
        |CR Management  0 / 2 features granted|
        |Reports  0 / 1 features granted|
        |ITR Management  0 / 1 features granted|
        |User Management  0 / 2 features granted|
        |Analytics  0 / 2 features granted|
        |AA Management  0 / 3 features granted|
        |Bureau  0 / 1 features granted|
        |Digital Flow  0 / 1 features granted|

        Scenario: validating search functionality on privilage page
          Then I should see the option as data range,name and filterBy with submit and reset button
          Then I should enter the name as "sanity"
          Then I should click on search button
          Then I should see the searched result in datatable with the header

          Scenario: validating View Privilege page
            When I should enter the name as "sanity"
            Then Click on Action dropdown
            Then We should able to see options as
              |View Details|
              |Edit Details|
            Then Click on View Details option
#            Then I should see filds with non editable and buttons are
#              | Close|

              Scenario: validating Edit Privilege page
                When I should enter the name as "sanity"
                Then Click on Action dropdown
                Then We should able to see options as
                  |View Details|
                  |Edit Details|
                Then Click on Edit Details option
#                Then I should see filds with editable and buttons are
#                  | Submit|
#                  | Close |

