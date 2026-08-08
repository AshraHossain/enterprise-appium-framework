@android @wdio
Feature: WDIO Demo App Login - Android
  As a user of the WDIO Demo App on Android
  I want to be able to log in with valid credentials
  So that I can access the application features

  Background:
    Given the WDIO Demo App is launched on Android
    And the user navigates to the Login screen

  @smoke @positive
  Scenario: Successful login with valid credentials
    When the user enters email "alice@example.com" and password "10203040"
    And the user taps the Login button
    Then the user should be logged in successfully

  @smoke @positive
  Scenario: Successful login using quick-fill valid user button
    When the user taps the Login Valid User button
    Then the user should be logged in successfully

  @regression @negative
  Scenario: Failed login with invalid credentials
    When the user taps the Login Invalid User button
    Then the user should see a login error message
    And the error message should contain "Invalid"

  @regression @negative
  Scenario Outline: Failed login with various invalid inputs
    When the user enters email "<email>" and password "<password>"
    And the user taps the Login button
    Then the user should see a login error message

    Examples:
      | email                | password |
      | wrong@example.com    | wrongpass|
      | alice@example.com    | badpass  |
      | notanemail           | 10203040 |
