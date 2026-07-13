package com.amazon.test.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static final Properties properties = new Properties();

    static {
        String configFileName = "config.properties";
        try (InputStream inputStream = ConfigReader.class.getClassLoader().getResourceAsStream(configFileName)) {
            if (inputStream == null) {
                throw new RuntimeException("Configuration file '" + configFileName + "' not found in the classpath.");
            }
            properties.load(inputStream);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load configuration file: " + configFileName, e);
        }
    }

    public static String getUrl() {
        return getProperty("url");
    }

    public static String getBrowser() {
        return getProperty("browser");
    }

    public static int getImplicitWait() {
        try {
            return Integer.parseInt(getProperty("implicitWait"));
        } catch (NumberFormatException e) {
            throw new RuntimeException("Invalid value for 'implicitWait'. Expected an integer.", e);
        }
    }

    public static int getExplicitWait() {
        try {
            return Integer.parseInt(getProperty("explicitWait"));
        } catch (NumberFormatException e) {
            throw new RuntimeException("Invalid value for 'explicitWait'. Expected an integer.", e);
        }
    }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(getProperty("headless"));
    }

    private static String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            throw new RuntimeException("Property '" + key + "' not specified in the configuration file.");
        }
        return value.trim();
    }
}
