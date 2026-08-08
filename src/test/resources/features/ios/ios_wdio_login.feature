@ios @wdio
Feature: WDIO Demo App Login - iOS
  As a user of the WDIO Demo App on iOS
  I want to be able to log in with valid credentials
  So that I can access the application features

  Background:
    Given the WDIO Demo App is launched on iOS
    And the iOS user navigates to the Login screen

  @smoke @positive
  Scenario: Successful login with valid credentials on iOS
    When the iOS user logs in with email "alice@example.com" and password "10203040"
    Then the iOS user should be logged in successfully
