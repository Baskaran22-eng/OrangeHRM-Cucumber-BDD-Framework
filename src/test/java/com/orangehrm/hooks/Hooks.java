package com.orangehrm.hooks;

import com.orangehrm.factory.DriverFactory;



import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
public class Hooks {

     @Before
    public void setUp() {

        System.out.println("Starting browser...");

        DriverFactory.initDriver();
    }

    @After
    public void tearDown(Scenario scenario) {

        WebDriver driver = DriverFactory.getDriver();
   try {

            if (driver != null && scenario.isFailed()) {

                System.out.println("Scenario failed! Capturing screenshot...");

                byte[] screenshot =
                        ((TakesScreenshot) driver)
                        .getScreenshotAs(OutputType.BYTES);

                scenario.attach(
                        screenshot,
                        "image/png",
                        "Failure Screenshot"
                );

                System.out.println("Screenshot attached successfully.");

            }

        } catch (Exception e) {

            System.out.println("Screenshot capture failed: " + e.getMessage());

        } finally {

            if (driver != null) {

                DriverFactory.quitDriver();

                System.out.println("Browser closed.");
            }
        }

        System.out.println(
                "Scenario completed: " + scenario.getName()
        );
    }
}
