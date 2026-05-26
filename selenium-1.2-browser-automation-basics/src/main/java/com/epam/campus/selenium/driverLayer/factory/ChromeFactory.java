package com.epam.campus.selenium.driverLayer.factory;

import com.epam.campus.selenium.driverLayer.DriverConfig;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ChromeFactory extends DriverFactory {

    public static WebDriver create(DriverConfig config) {

        ChromeOptions options = new ChromeOptions();

        options.addArguments("--start-maximized");

        return new ChromeDriver(options);
    }
}
