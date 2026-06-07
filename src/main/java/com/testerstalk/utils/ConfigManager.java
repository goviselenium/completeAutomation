package com.testerstalk.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Configuration Manager for handling environment-specific properties
 * Author: Testers Talk
 */
public class ConfigManager {
    
    private static final Logger logger = LogManager.getLogger(ConfigManager.class);
    private static Properties properties;
    private static final String DEFAULT_ENV = "dev";

    static {
        loadProperties();
    }

    /**
     * Load properties file based on environment
     */
    private static void loadProperties() {
        String environment = System.getProperty("TEST_EXECUTION_ENV", DEFAULT_ENV);
        String propertiesFile = "src/test/resources/config_" + environment + ".properties";
        
        properties = new Properties();
        try (FileInputStream fis = new FileInputStream(propertiesFile)) {
            properties.load(fis);
            logger.info("Properties loaded from: " + propertiesFile);
        } catch (IOException e) {
            logger.warn("Failed to load properties from: " + propertiesFile + ". Using defaults.", e);
        }
    }

    /**
     * Get property value
     */
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    /**
     * Get property value with default
     */
    public static String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }

    /**
     * Get integer property
     */
    public static int getIntProperty(String key, int defaultValue) {
        try {
            return Integer.parseInt(properties.getProperty(key, String.valueOf(defaultValue)));
        } catch (NumberFormatException e) {
            logger.error("Invalid integer property: " + key, e);
            return defaultValue;
        }
    }

    /**
     * Get boolean property
     */
    public static boolean getBooleanProperty(String key, boolean defaultValue) {
        String value = properties.getProperty(key, String.valueOf(defaultValue));
        return Boolean.parseBoolean(value);
    }
}
