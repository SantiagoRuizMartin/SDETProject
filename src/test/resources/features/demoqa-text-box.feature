@demoqa
Feature: DemoQA text box form
  Scenario: Display the submitted name and email
    Given I am on the DemoQA text box page
    When I enter the name "Santiago Ruiz" and email "santiago@example.com"
    And I submit the text box form
    Then the submitted name is "Santiago Ruiz" and email is "santiago@example.com"


  