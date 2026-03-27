Feature: User Login with Username and Password
 
  Scenario: Successful login using valid username and password
    Given the user navigates to the Impacteers login page
    When the user selects Employer and enters the username "<username>" and "<password>"
    Then the user should be successfully logged in and verify "Lenin Bharathi"
 
    Examples:
      | username          | password |
      | lenin@yopmail.com | Gdnr@0118 |