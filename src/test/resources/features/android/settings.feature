@android @settings
Feature: Android Settings App
  As a user of the Android Settings app
  I want to navigate through settings menus
  So that I can verify the Settings app is accessible and navigable

  @smoke
  Scenario: Verify Settings home screen loads
    Given the Android Settings app is launched
    Then the Settings home screen should be displayed

  @regression
  Scenario: Navigate to Network and Internet settings
    Given the Android Settings app is launched
    When the user navigates to Network and Internet settings
    Then the Settings home screen should be displayed

  @regression
  Scenario: Navigate to Apps settings
    Given the Android Settings app is launched
    When the user navigates to Apps settings
    Then the Settings home screen should be displayed
