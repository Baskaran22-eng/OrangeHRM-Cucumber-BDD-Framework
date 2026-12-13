package com.orangehrm.steps;

import com.orangehrm.config.ConfigReader;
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
}

