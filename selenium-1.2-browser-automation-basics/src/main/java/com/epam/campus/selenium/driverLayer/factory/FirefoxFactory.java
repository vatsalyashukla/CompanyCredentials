package com.epam.campus.selenium.driverLayer.factory;

import com.epam.campus.selenium.driverLayer.DriverConfig;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class FirefoxFactory {

    public static WebDriver create(DriverConfig config) {

        FirefoxOptions options = new FirefoxOptions();

        return new FirefoxDriver(options);
    }
}