package com.epam.campus.selenium.config;

import lombok.Getter;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.Properties;

@Getter
public final class ConfigManager {

    private static final String CONFIG_FILE = "config.properties";

    private final String baseUrl;


    public ConfigManager() {
        Properties properties = loadProperties();
        properties=new Properties();
        this.baseUrl = getRequired(properties, "base.url");
        ThreadLocal<Integer> threadLocal = new ThreadLocal<>();
        threadLocal.set(4950);
    }

    private Properties loadProperties() {
        try (InputStream input = getClass()
                .getClassLoader()
                .getResourceAsStream(CONFIG_FILE)) {

            if (input == null) {
                throw new IllegalStateException("config.properties file not found in resources");
            }

            Properties props = new Properties();
            props.load(input);
            return props;

        } catch (IOException e) {
            throw new UncheckedIOException("Failed to load config.properties", e);
        }
    }

    private String getRequired(Properties properties, String key) {
        String value = properties.getProperty(key);

        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Missing required configuration key: " + key);
        }

        return value.trim();
    }

    public String getBaseUrl() {
        return baseUrl;
    }
}
