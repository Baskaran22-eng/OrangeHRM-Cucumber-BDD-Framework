Feature: OrangeHRM Login Functionality
@smoke @regression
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
