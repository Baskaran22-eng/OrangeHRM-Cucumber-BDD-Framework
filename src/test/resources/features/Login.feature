Feature: OrangeHRM Login Functionality
@smoke
@critical
@allure.label.epic:OrangeHRM
@allure.label.feature:Login
@allure.label.story:ValidLogin

Scenario: Verify login with multiple credentials
  Given I am on OrangeHRM login page
  When I enter the following login details
    | username | password |
    | Admin    | admin123 |
  And I click the login button
  Then I should see the dashboard


@regression
@negative
@allure.label.epic:OrangeHRM
@allure.label.feature:Login
@allure.label.story:InvalidLogin

Scenario Outline: Verify login with invalid credentials
  Given I am on OrangeHRM login page
  When I enter username "<username>" and password "<password>"
  And I click the login button
  Then I should see an error message "<expectedMessage>"

Examples:
  | username    | password | expectedMessage    |
  | InvalidUser | admin123 | Invalid credentials |
  | Admin       | Wrong123 | Invalid credentials |
  | InvalidUser | Wrong123 | Invalid credentials |

@regression
@negative
@allure.label.epic:OrangeHRM
@allure.label.feature:Login
@allure.label.story:EmptyFieldValidation

Scenario Outline: Verify login with empty fields
  Given I am on OrangeHRM login page
  When I enter username "<username>" and password "<password>"
  And I click the login button
  Then I should see username error "<usernameError>" and password error "<passwordError>"

Examples:
  | username | password | usernameError | passwordError |
  |          |          | Required      | Required      |
  | Admin    |          |               | Required      |
  |          | admin123 | Required      |               |

@sanity
@allure.label.epic:OrangeHRM
@allure.label.feature:Logout
@allure.label.story:SuccessfulLogout

Scenario: Verify successful logout
  Given I am on OrangeHRM login page
  When I enter username "Admin" and password "admin123"
  And I click the login button
  Then I should see the dashboard
  When I click the profile menu
  And I click logout
  Then I should be redirected to the login page