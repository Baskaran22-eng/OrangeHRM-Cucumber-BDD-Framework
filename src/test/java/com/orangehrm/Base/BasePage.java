package com.orangehrm.Base;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.orangehrm.config.ConfigReader;

public class BasePage {
    
    protected WebDriver driver;
    protected WebDriverWait wait;

    public BasePage(WebDriver driver) {

        this.driver = driver;

        int explicitWait = Integer.parseInt(
                ConfigReader.getProperty("explicitWait"));

        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(explicitWait));
    }

    // Wait until element is visible
    protected WebElement waitForVisibility(By locator) {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // Wait until element is clickable
    protected WebElement waitForClickability(By locator) {

        return wait.until(
                ExpectedConditions.elementToBeClickable(locator));
    }

    // Click element
    protected void click(By locator) {

        waitForClickability(locator).click();
    }

    // Enter text
    protected void sendKeys(By locator, String text) {

        waitForVisibility(locator).sendKeys(text);
    }

    // Get element text
    protected String getText(By locator) {

        return waitForVisibility(locator).getText();
    }

    // Check element visibility
    protected boolean isDisplayed(By locator) {

        try {

            return waitForVisibility(locator).isDisplayed();

        } catch (org.openqa.selenium.TimeoutException e) {

            return false;
        }
    }
}
