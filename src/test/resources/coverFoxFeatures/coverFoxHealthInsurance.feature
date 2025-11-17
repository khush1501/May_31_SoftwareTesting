Feature: coverFox Health Insurance test 
Scenario: Validiate CoverFox Health Insurance plan for single person
Given I am on home page
When I click on get started button 
And I click on next page
And I provide age as "34" and click on next button
And I provide pincode as "441601",mobNum as "8888888888" and click on continue button
Then matching Health insurance Plans should be displayed as "48"


Scenario: TC02 validiate CoverFox address details page error
Given I am on home page
When I click on get started button 
And I click on next page
And I provide age as "34" and click on next button
And I click on continue button 
Then validiate the error message 

