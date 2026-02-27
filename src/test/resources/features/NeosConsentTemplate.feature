Feature: Consent Template with creating consent Template in Neos
  Background:
    Given I navigate to the Neos login page
    When I login to Neos with username and password
    Then I should see the dashboard page
    When I do mouseover on vertical sidebar
    Then I should see the Consent Management option and click on it
    Then I should see Consent Template and click on it

    Scenario: Validating consent Template Page
      Then I should see the table of existing consent template table with the Header as
        | Template Name |
        | Template Code |
        | Description   |
        | Created By    |
        | Updated By    |
        | Status        |
        | Action        |
      And i should see the ADDTemplate Button

      @sanity
      Scenario: To create new consent Template with Analytics Run Mode as Automatic
        When Click on the Add Template Button
        Then New Consent Template page should be load
        Then Fill the Consent Template details as  Consent Template name as AutomationWithAutomaticwithSysteamDate&Time
        And Filling Consent Template code same with Consent Template name.
        And fill redirection Url as "https://www.google.com/"
        And filled description as per "created by automation"
        Then Click on the Consent Details: and fill the details with Analytics Run Mode as "Automatic"
        Then we should able to see  Data Readiness Mode and Execution Timeout dropdown
        Then validation value for Data Readiness Mode
          | Partial Data          |
          | Complete Data         |
          | Partial Complete Data |
        Then Select value Data Readiness Mode is " Complete Data "
        And Select Execution Timeout form the dropdown as "None"
          | None       |
          | 30 seconds |
          | 1 minute   |
          | 2 minutes   |
          | 3 minutes   |
          | 4 minutes   |
          | 5 minutes   |
          | 6 minutes   |
          | 7 minutes   |
          | 8 minutes   |
          | 9 minutes   |
          | 10 minutes  |
        Then Select the Sahamati Template Code code as "CT001 - Loan Underwriting"
        | CT001 - Loan Underwriting |
        | CT003 - Loan Monitoring Risk |
        | CT004 - Wealth Management Insights |
        | CT006 - Insurance Income Verification |
        | CT008 - Personal Finance Management:- Insights and Categorization|
        | CT010 - FNO Onboarding Verification                              |
        | CT019 - Self Access Consent                                      |
        | CT035 - Loan Collection Monitoring                               |
        | CT040 - Bank Account Verification                                |
        | CT042 - Counterparty Risk Assessment                             |
        | CT043 - Employee Investment Compliance                           |
        | CT045 - Financial Due Diligence                                  |
        | CT046 - Govt Scheme Efficacy Monitoring                          |
        Then Click on Submit Button.
  Then Click on Yes button for the confirmation of submit


#  @sanity
#        Scenario: To create new consent Template with Analytics Run Mode as Manual
#    When Click on the Add Template Button
#    Then New Consent Template page should be load
#    Then Fill the Consent Template details as  Consent Template name as "AutomationWithmanualwithSysteamDate&Time"
#    And Filling Consent Template code same with Consent Template name.
#    And fill redirection Url as "https://www.google.com/"
#    And filled description as per "created by automation"
#    Then Click on the Consent Details: and fill the details with Analytics Run Mode as "Manual"
#    Then Select the Sahamati Template Code code as "Value"
#      | CT001 - Loan Underwriting |
#      | CT003 - Loan Monitoring Risk |
#      | CT004 - Wealth Management Insights |
#      | CT006 - Insurance Income Verification |
#      | CT008 - Personal Finance Management:- Insights and Categorization|
#      | CT010 - FNO Onboarding Verification                              |
#      | CT019 - Self Access Consent                                      |
#      | CT035 - Loan Collection Monitoring                               |
#      | CT040 - Bank Account Verification                                |
#      | CT042 - Counterparty Risk Assessment                             |
#      | CT043 - Employee Investment Compliance                           |
#      | CT045 - Financial Due Diligence                                  |
#      | CT046 - Govt Scheme Efficacy Monitoring                          |
#    Then Click on Submit Button.
#
