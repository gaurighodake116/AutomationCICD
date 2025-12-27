Feature: Error validations
I want to use this template  for my feature file

@ErrorValidation

Scenario Outline:Negative test of submitting the order
Given I landed on Ecommerce Page
When Logged in with username <name> and password <password>
Then "Incorrect email or password." Error message is displayed

Examples:
|name | password|
|learnAutomation@gmail.com| wrong25@|



