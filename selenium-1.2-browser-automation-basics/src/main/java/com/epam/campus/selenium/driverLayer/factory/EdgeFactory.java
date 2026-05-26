package com.epam.campus.selenium.driverLayer.factory;

import com.epam.campus.selenium.driverLayer.DriverConfig;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class EdgeFactory {
    public static WebDriver create(DriverConfig config) {

        EdgeOptions options = new EdgeOptions();

        options.addArguments("--start-maximized");

        return new EdgeDriver(options);
    }
}
