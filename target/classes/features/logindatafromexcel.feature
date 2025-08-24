
Feature: Login functionality with data from Excel

  Scenario: User should be able to login using data from Excel
    Given User reads login data from Excel and logs in
    #When User enter username and password
    #And User click on login button
    #Then User should navigate to Home page

  @Tagrun2
  Scenario: Validate login functionality with data table
    Given User navigate to login page
    When User has entered credentials
         |userName     |password    |
         |standard_user|secret_sauce|
    And User click on login button
    Then User should navigate to Home page

