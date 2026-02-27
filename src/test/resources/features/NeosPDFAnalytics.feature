Feature: Consent submenu with raising consent in Neos
  Background:
    Given I navigate to the Neos login page
    When I login to Neos with username and password
    Then I should see the dashboard page
    When I do mouseover on vertical sidebar
    Then I should see the Analytic option and click on it
    Then I should see PDFAnalytic and click on it

    Scenario: uploading for PDF non protected file
      Then I should see the New request button and click on it
      Then I should add Traking id as "AutomationPDFNonProtected" with date and time
      Then I should click on Brows button and uploadPDF file as input
      Then I should click on submit button
      Then I should see the confirmation message and click on Yes button

      Scenario: Download the PDF analytic report for non protected file
        Then I should able to search tracking id with tracking Id
        Then wait for status as "COMPLETED" for the uploaded file with tracking id
        Then I should see the action button with option
        Then I should click on Download button
        Then I should see the downloaded file in my system and validate the file name with tracking id

        Scenario: Validation of PDF Anlylitics UI
          Then i should able to see datatable with header as
            |Tracking Id|
            |Statements|
            |Pages|
          |Created By|
          |Status    |
          |SUBSTATUS |
            |ACTION|
            Then I should see the search features with following options Date Range, Status, Tracking Id and created By with Submit and Reset button and New Request button
