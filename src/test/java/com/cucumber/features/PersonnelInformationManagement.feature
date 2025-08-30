Feature: Create employee with valid information

  @tag1
  Scenario: Navigate to the PIM module and create a new employee
    Given the user is on the home page
    When the user verifies that the login page is displayed
    And the user enters valid credentials
    And the user clicks on the PIM link
    And the user clicks on the Add Employee link
    And the user enters the employees personal information
    And the employee details page is displayed
    And the user saves the form data