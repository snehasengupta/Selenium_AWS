package com.amazon.test.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class TestDataReader {
    private static final Properties properties = new Properties();

    static {
        String dataFileName = "testdata.properties";
        try (InputStream inputStream = TestDataReader.class.getClassLoader().getResourceAsStream(dataFileName)) {
            if (inputStream == null) {
                throw new RuntimeException("Test data file '" + dataFileName + "' not found in the classpath.");
            }
            properties.load(inputStream);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load test data file: " + dataFileName, e);
        }
    }

    public static String getSearchKeyword() {
        return getProperty("searchKeyword").trim();
    }

    public static String getInvalidUserId() {
        return getProperty("invalidUserId").trim();
    }

    public static String getEmptySearchKeyword() {
        return getProperty("emptySearchKeyword");
    }

    public static String getLoginTestEmail() {
        return getProperty("loginTestEmail").trim();
    }

    public static String getLoginTestPassword() {
        return getProperty("loginTestPassword").trim();
    }

    public static String getStableProductUrl() {
        return getProperty("stableProductUrl").trim();
    }

    private static String getProperty(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            throw new RuntimeException("Property '" + key + "' not specified in the test data file.");
        }
        return value;
    }
}
