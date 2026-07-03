
@feature_user_login
Feature: InternalUsersLoginIntoSyste

Background: 
  Given the user is on the login page of the system

@valid-login-sso
Scenario Outline: Internal users login into system using SSO
  When the user clicks on the "Login with SSO" button
  And the user enters <username>
  And the user enters <password>
  And the user clicks on the "Submit" button
  Then the user should be redirected to the dashboard/homepage
  And a welcome message is displayed with the user's name
  And the user has access to all authorized features
  And the session is created successfully
  And the login timestamp is recorded in the user activity log
  And no error messages are displayed

  Examples:
    | username        | password       |
    | valid_username  | valid_password  |

@valid-login-sso
Scenario Outline: Internal users login into system using SSO
  When the user clicks on the "Login with SSO" button
  And the user enters valid SSO username "<username>"
  And the user enters valid SSO password "<password>"
  And the user clicks on the "Submit" button
  Then the user is redirected to the designated landing page based on their role
  And the landing page displays relevant information and features
  And the URL in the browser matches the expected landing page URL
  And the user sees a personalized greeting on the landing page
  And no error messages are displayed
  And the session is active and valid

Examples:
  | username                | password            |
  | john.doe@example.com    | SecurePassword123!   |

@valid-sso-login
Scenario Outline: Internal users login into system using SSO
  When I log in to the system using valid SSO credentials
  And I navigate to a different feature or page within the system
  And I close the browser without logging out
  And I reopen the browser and navigate back to the system
  Then the user is still logged in upon returning to the system
  And the user can access all previously available features
  And the session timeout is not triggered
  And no login prompt is displayed
  And the user’s name is displayed in the header
  And the user can navigate freely without re-authentication

Examples:
  | username | password |
  | <username> | <password> |

@valid-login
Scenario Outline: Internal users login into system using SSO
  When the user clicks on the "Login with SSO" button in <browser>
  And the user enters valid SSO username
  And the user enters valid SSO password
  And the user clicks on the "Submit" button in <browser>
  Then the user successfully logs in on <browser>
  And both sessions are active and valid
  And the user can access all features in both browsers
  And no error messages are displayed in either browser
  And the login attempts are logged in the system

Examples:
  | browser   |
  | Browser A |
  | Browser B |

  @valid-login
  Scenario Outline: Internal users login into system using SSO
    When the user clicks on the "Login with SSO" button
    And the user enters <username>
    And the user enters <password>
    And the user clicks on the "Submit" button
    Then the user should be redirected to the dashboard/homepage
    And the user should see a welcome message with the user's name
    And the user should have access to all authorized features
    And the session should be created successfully
    And the login timestamp should be recorded in the user activity log
    And no error messages should be displayed

    Examples:
      | username         | password       |
      | valid_username   | valid_password  |

@valid-login-using-sso
Scenario Outline: Internal users login into system using SSO
  When the user clicks on the "Login with SSO" button
  And the user enters valid SSO username "<username>"
  And the user enters valid SSO password "<password>"
  And the user clicks on the "Submit" button
  Then the user is redirected to the dashboard/homepage
  And a welcome message is displayed with the user's name
  And the user has access to all authorized features
  And the session is created successfully
  And the mobile interface is responsive and user-friendly
  And no error messages are displayed

  Examples:
    | username                | password            |
    | john.doe@example.com    | SecurePassword123!   |

  @valid-login
  Scenario Outline: Internal users login into system using SSO
    When the user clicks on the "Login with SSO" button
    And the user enters <username>
    And the user enters <password>
    And the user clicks on the "Submit" button
    Then the user is redirected to the dashboard/homepage
    And a welcome message is displayed with the user's name
    And the user has access to new features based on the updated role
    And the session is created successfully
    And the login timestamp is recorded in the user activity log
    And no error messages are displayed

    Examples:
      | username         | password       |
      | valid_username   | valid_password  |
