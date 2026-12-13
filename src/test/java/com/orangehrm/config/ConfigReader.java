package com.orangehrm.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    
    private static final Properties properties = new Properties();

    static {

        try {

            FileInputStream file = new FileInputStream(
                "src/test/resources/config.properties"
            );

            properties.load(file);

            file.close();

        } catch (IOException e) {

            throw new RuntimeException(
                "Failed to load config.properties file", e
            );
        }
    }

    public static String getProperty(String key) {

       // First check Java system properties
    String value = System.getProperty(key);

    // If not available, read from config.properties
    if (value == null || value.trim().isEmpty()) {
        value = properties.getProperty(key);
    }

    if (value == null || value.trim().isEmpty()) {

        throw new RuntimeException(
                "Property not found: " + key
        );
    }

    return value.trim();
    }
}
