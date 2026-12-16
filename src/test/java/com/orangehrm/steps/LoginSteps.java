package com.orangehrm.steps;

import com.orangehrm.config.ConfigReader;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.factory.DriverFactory;
import io.cucumber.datatable.DataTable;
import com.orangehrm.pages.LoginPage;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import java.util.Map;

import org.junit.jupiter.api.Assertions;

public class LoginSteps {
    
     private LoginPage loginPage;
    private DashboardPage dashboardPage;

    @Given("I am on OrangeHRM login page")
public void i_am_on_orangehrm_login_page() {

    DriverFactory.getDriver().get(
            ConfigReader.getProperty("url")
    );
    
    loginPage = new LoginPage(
            DriverFactory.getDriver()
    );
}

    @When("I enter the following login details")
    public void i_enter_the_following_login_details(DataTable dataTable) {

        Map<String, String> loginData = dataTable.asMaps().get(0);

        loginPage.enterUsername(loginData.get("username"));
        loginPage.enterPassword(loginData.get("password"));
    }

    @When("I enter username {string} and password {string}")

public void i_enter_username_and_password(String username, String password) {

    loginPage.enterUsername(username);
    loginPage.enterPassword(password);
}

    @And("I click the login button")

    public void i_click_the_login_button() {

        loginPage.clickLogin();
    }

     @Then("I should see the dashboard")
    public void i_should_see_the_dashboard() {

        Assertions.assertTrue(
                loginPage.isDashboardDisplayed(),
                "Dashboard was not displayed after successful login"
        );
    }
    @Then("I should see an error message {string}")
public void i_should_see_an_error_message(String expectedMessage) {

    Assertions.assertTrue(
            loginPage.isLoginErrorDisplayed(),
            "Invalid login error message was not displayed"
    );
    Assertions.assertEquals(
            expectedMessage,
            loginPage.getLoginErrorMessage(),
            "The displayed error message does not match the expected message"
    );

    }
    @Then("I should see username error {string} and password error {string}")
public void i_should_see_username_error_and_password_error(
        String expectedUsernameError,
        String expectedPasswordError) {

    if (!expectedUsernameError.isEmpty()) {
        Assertions.assertEquals(
            expectedUsernameError,
            loginPage.getUsernameErrorMessage(),
            "Username validation message did not match"
        );
    }

    if (!expectedPasswordError.isEmpty()) {
        Assertions.assertEquals(
            expectedPasswordError,
            loginPage.getPasswordErrorMessage(),
            "Password validation message did not match"
        );
    }
        }
        @When("I click the profile menu")
    public void i_click_the_profile_menu() {
        dashboardPage = new DashboardPage(DriverFactory.getDriver());
        dashboardPage.clickProfileMenu();
    }

    @When("I click logout")
    public void i_click_logout() {
        dashboardPage.clickLogout();
    }

    @Then("I should be redirected to the login page")
public void i_should_be_redirected_to_the_login_page() {
    LoginPage loginPage = new LoginPage(DriverFactory.getDriver());

    Assertions.assertTrue(
        loginPage.isLoginPageDisplayed(),
        "Login page was not displayed after logout"
    );
}
    
}

