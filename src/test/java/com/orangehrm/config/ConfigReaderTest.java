package com.orangehrm.config;

public class ConfigReaderTest {
    public static void main(String[] args) {

        System.out.println("Application URL: "
                + ConfigReader.getProperty("url"));

        System.out.println("Browser: "
                + ConfigReader.getProperty("browser"));

        System.out.println("Explicit Wait: "
                + ConfigReader.getProperty("explicitWait"));

        System.out.println("Implicit Wait: "
                + ConfigReader.getProperty("implicitWait"));

        System.out.println("Headless: "
                + ConfigReader.getProperty("headless"));
    }
}
