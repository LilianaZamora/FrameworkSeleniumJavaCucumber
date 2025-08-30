Feature: Log in to the system with valid credentials

  @tag1
  Scenario: Log into the system 
    Given the user is on the home page
    When the user verifies that the login page is displayed
    And the user enters valid credentials
    Then the user should be redirected to the dashboard
