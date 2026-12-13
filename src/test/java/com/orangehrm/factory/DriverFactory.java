package com.orangehrm.factory;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import com.orangehrm.config.ConfigReader;

public class DriverFactory {
    
    private static final ThreadLocal<WebDriver> driver =
            new ThreadLocal<>();

    // Initialize browser
    public static void initDriver() {

        String browser = ConfigReader.getProperty("browser");
        boolean headless = Boolean.parseBoolean(
                ConfigReader.getProperty("headless"));

        WebDriver webDriver;

        switch (browser.toLowerCase()) {

            case "chrome":

                ChromeOptions chromeOptions = new ChromeOptions();

                chromeOptions.addArguments("--start-maximized");

                if (headless) {
                    chromeOptions.addArguments("--headless=new");
                }

                webDriver = new ChromeDriver(chromeOptions);

                break;

            case "edge":

                EdgeOptions edgeOptions = new EdgeOptions();

                edgeOptions.addArguments("--start-maximized");

                if (headless) {
                    edgeOptions.addArguments("--headless=new");
                }

                webDriver = new EdgeDriver(edgeOptions);

                break;

            default:

                throw new IllegalArgumentException(
                        "Unsupported browser: " + browser);
        }

        // Configure implicit wait
        int implicitWait = Integer.parseInt(
                ConfigReader.getProperty("implicitWait"));

        webDriver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(implicitWait));

        driver.set(webDriver);
    }

    // Get current browser instance
    public static WebDriver getDriver() {

        return driver.get();
    }

    // Close browser
    public static void quitDriver() {

        if (driver.get() != null) {

            driver.get().quit();

            driver.remove();
        }
    }
}
