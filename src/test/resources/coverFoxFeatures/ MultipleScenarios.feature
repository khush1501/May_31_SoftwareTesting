Feature: coverFox Health Insurance test
Background:
Given I am on home page 
Given I login to application

@login
Scenario: Validiate CoverFox Health Insurance plan for single person
When I click on get started button 
And I click on next page
And I provide age as "28" and click on next button
And I provide pincode as "441660",mobNum as "6666666666" and click on continue button
Then matching Health insurance Plans should be displayed as "48"

@payment
Scenario: TC02:Validiate CoverFox Car Insurance
When I click on carInusurance button 
And I provide valid RTO number and click on quotes button
And  I provide valid details and on view quotes button
Then I should get plan details
@policy
Scenario: TC03:Validiate CoverFox Bike Insurance
When I click on bikeInsurance button
And I provide valid RTO number and click on view quotes button
And  I provide valid details and click on view quotes button
Then I should get plan details

