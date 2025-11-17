Feature: Multiple data test for  coverFox HealthInsurance

  Scenario Outline: TC01:Validiate CoverFox Health Insurance plan for single person with multiple test
    Given I am on home page
    When I click on get started button
    And I click on next page
    And I provide "<age>" and click on next button
    And I provide pincode as "<pincode>",mobNum as "<mobNum>" and click on continue button
    Then matching Health insurance Plans should be displayed "<Result>"

    Examples:
      | age | pincode | mobNum     | result |
      | 23  | 441321  | 1111111111 | 90     |
      | 26  | 420021  | 2222222222 | 80     |
      | 23  | 401222  | 1113331111 | 70     |
