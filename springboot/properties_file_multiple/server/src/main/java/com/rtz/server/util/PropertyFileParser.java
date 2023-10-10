package com.rtz.server.util;

import java.io.FileInputStream;
import java.util.Properties;

public class PropertyFileParser {
    private Properties properties;

    public PropertyFileParser(String filePath) {
        properties = new Properties();
        FileInputStream fileInputStream = null;
        try {
            // Provide the path to your property file
            fileInputStream = new FileInputStream(filePath);

            // Load the property file
            properties.load(fileInputStream);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Close the input stream
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public String getStringProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }

    public int getIntProperty(String key, int defaultValue) {
        String value = properties.getProperty(key);
        if (value != null) {
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
        // Return the default value if parsing fails or the key is not found
        return defaultValue;
    }

}