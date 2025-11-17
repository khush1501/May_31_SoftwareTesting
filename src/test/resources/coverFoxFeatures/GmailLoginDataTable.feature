Feature: Study Data table in BDD
Scenario:   Test Gmail login
Given I am on login page
When  I provide details and click on login page
|userName|password|msg|
|test123|1233|welcome|
|test111|1298|thank you|
Then I should navigate to Inbox
