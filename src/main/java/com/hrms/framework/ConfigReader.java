package com.hrms.framework;

import java.io.InputStream;
import java.util.Properties;

public final class ConfigReader {
    private static final Properties properties = new Properties();

    static {
        try (InputStream input = ConfigReader.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (input == null) throw new RuntimeException("config.properties not found");
            properties.load(input);
        } catch (Exception e) {
            throw new RuntimeException("Unable to load config.properties", e);
        }
    }

    private ConfigReader() {}

    public static String get(String key) {
        String systemValue = System.getProperty(key);
        String environmentValue = System.getenv(key.replace('.', '_').toUpperCase());
        if (systemValue != null) return systemValue;
        if (environmentValue != null) return environmentValue;
        return properties.getProperty(key);
    }

    public static int getInt(String key) {
        return Integer.parseInt(get(key));
    }
}
