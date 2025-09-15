@LoginTest
Feature: Login in https://www.saucedemo.com/
  Background: Login successfully with correct username and password
    Given I navigate to localhost URL
  @TC-ID-01
  Scenario: Verify that user can login successfully with correct username and password
    When I login Username: test123 and Password: 123456 on Login Page