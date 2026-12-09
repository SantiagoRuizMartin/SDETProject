@demoqa
Feature: DemoQA checkbox form

  Scenario: All the checkboxes should be checked when clicking on the home checkbox and expand all button
    Given I am on the DemoQA checkbox page
    When I click on the home checkbox
    And I click on expand all button
    Then All the checkboxes should be checked

  Scenario: All the checkboxes should be unchecked when expand all button is clicked
    Given I am on the DemoQA checkbox page
    When I click on expand all button
    Then All the checkboxes should be unchecked
