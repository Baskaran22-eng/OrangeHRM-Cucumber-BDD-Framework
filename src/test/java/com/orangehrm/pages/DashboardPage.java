package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.orangehrm.Base.BasePage;

public class DashboardPage extends BasePage {
    
    // Dashboard locators
    private final By profileMenu =
            By.cssSelector(".oxd-userdropdown-tab");

    private final By logoutButton =
            By.xpath("//a[normalize-space()='Logout']");

    // Constructor
    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    // Page actions
    public void clickProfileMenu() {
        click(profileMenu);
    }

    public void clickLogout() {
        click(logoutButton);
    }
}
