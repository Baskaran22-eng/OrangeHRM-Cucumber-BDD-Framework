package com.orangehrm.pages;

import org.openqa.selenium.By;
import com.orangehrm.Base.BasePage;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    // Login page locators
    private final By username =By.name("username");

    private final By password =By.name("password");

    private final By loginButton =By.cssSelector("button[type='submit']");

    private final By dashboardHeading =By.xpath("//h6[normalize-space()='Dashboard']");

    // Invalid login error message
    private final By loginError =By.cssSelector(".oxd-alert-content-text");

    // Field-level validation messages
    private final By usernameError = By.xpath("//div[@class='oxd-form-row']//span[@class='oxd-text oxd-text--span oxd-input-field-error-message oxd-input-group__message']");
    private final By passwordError = By.xpath("//div[@class='oxd-form-row']//span[@class='oxd-text oxd-text--span oxd-input-field-error-message oxd-input-group__message']");

    // Constructor
    public LoginPage(WebDriver driver) {
        super(driver);
    }

     // Page actions
    public void enterUsername(String user) {
        sendKeys(username, user);
    }

    public void enterPassword(String pass) {
        sendKeys(password, pass);
    }

    public void clickLogin() {
        click(loginButton);
    }

    public String getUsernameErrorMessage() {
        return getText(usernameError);
    }

    public String getPasswordErrorMessage() {
        return getText(passwordError);
    }

    // Validation methods
    public boolean isDashboardDisplayed() {
        return isDisplayed(dashboardHeading);
    }

    public boolean isLoginErrorDisplayed() {
        return isDisplayed(loginError);
    }

    public String getLoginErrorMessage() {
    return getText(loginError);
    }

    public boolean isUsernameErrorDisplayed() {
        return isDisplayed(usernameError);
    }

    public boolean isPasswordErrorDisplayed() {
        return isDisplayed(passwordError);
    }

    public boolean isLoginPageDisplayed() {
        return isDisplayed(username);
    }
        // Complete login action
    public void login(String user, String pass) {
        enterUsername(user);
        enterPassword(pass);
        clickLogin();
    }


}
