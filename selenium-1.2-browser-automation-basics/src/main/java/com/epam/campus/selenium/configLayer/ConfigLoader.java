package com.epam.campus.selenium.configLayer;

import com.epam.campus.selenium.driverLayer.BrowserType;
import com.epam.campus.selenium.driverLayer.ExecutionType;

import java.io.InputStream;
import java.util.Properties;

public class ConfigLoader {

    private ConfigLoader() {}

    public static FrameworkConfig load() {

        Properties properties = new Properties();

        try (InputStream input =
                     ConfigLoader.class.getClassLoader()
                             .getResourceAsStream("config.properties")) {

            if (input == null) {
                throw new RuntimeException("config.properties not found");
            }

            properties.load(input);

        } catch (Exception e) {
            throw new RuntimeException("Failed to load config", e);
        }

        return mapToFrameworkConfig(properties);
    }

    private static FrameworkConfig mapToFrameworkConfig(Properties props) {

        BrowserType browser = BrowserType.from(
                resolve(ConfigKeys.BROWSER, props)
        );

        ExecutionType executionType = ExecutionType.from(
                resolve(ConfigKeys.EXECUTION_TYPE, props)
        );

        String baseUrl = resolve(ConfigKeys.BASE_URL, props);

        if (baseUrl == null || baseUrl.isBlank()) {
            throw new RuntimeException("baseUrl is required");
        }

        return new FrameworkConfig(browser, executionType, baseUrl);
    }

    private static String resolve(String key, Properties props) {

        String value = System.getProperty(key);

        if (value != null && !value.isBlank()) {
            return value;
        }

        value = props.getProperty(key);

        if (value != null && !value.isBlank()) {
            return value;
        }

        throw new RuntimeException("Missing required config key: " + key);
    }
}