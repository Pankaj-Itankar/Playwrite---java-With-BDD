Feature: Login Page

  Scenario: Successful login with valid credentials
    Given I navigate to the Neos login page
    When I login to Neos with username and password
    Then I should see the dashboard page

    Scenario Outline: Unsuccessful login with invalid credentials
    Given I navigate to the Neos login page
    When I login to Neos with invalid username "<uname>" and password "<pwd>"
    Then I should see an error message "<errorMessage>"
    Examples:
      | uname         | pwd       | errorMessage                  |
      | checkk        | Test@1234 | Invalid username or password. |
      | first@tsp.com | checkk    | Invalid username or password. |


  Scenario: Verifing Login Page UI Elements
      Given I navigate to the Neos login page
      Then I should see the brand logo,SingnIn Header and Forgot Password link
