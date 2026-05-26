package com.epam.campus.selenium.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.URL;

public class DriverFactory {

    public static WebDriver getDriver(String browser) {
        try {

            if (browser.equalsIgnoreCase("chrome")) {
                return new RemoteWebDriver(
                        new URL("http://localhost:4444"),
                        new ChromeOptions()
                );
            }

            else if (browser.equalsIgnoreCase("cloud")) {

                String username = "vedantdev_FG2D7R";
                String accessKey = "nL6i38XXy8rpWAXEcMxx";

                String url = "https://" + username + ":" + accessKey +
                        "@hub-cloud.browserstack.com/wd/hub";

                ChromeOptions options = new ChromeOptions();

                options.setCapability("browserName", "Chrome");
                options.setCapability("browserVersion", "latest");

                // BrowserStack specific capabilities
                options.setCapability("bstack:options", new java.util.HashMap<String, Object>() {{
                    put("os", "Windows");
                    put("osVersion", "10");
                    put("projectName", "Selenium Grid Task");
                    put("buildName", "Build 1");
                    put("sessionName", "Google Test");
                }});

                return new RemoteWebDriver(new URL(url), options);
            }

        } catch (Exception e) {
            throw new RuntimeException("Driver creation failed", e);
        }

        return null;
    }
}