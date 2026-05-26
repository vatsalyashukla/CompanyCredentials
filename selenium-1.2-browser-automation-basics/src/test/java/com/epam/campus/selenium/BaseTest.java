package com.epam.campus.selenium;

import com.epam.campus.selenium.configLayer.ConfigLoader;
import com.epam.campus.selenium.configLayer.FrameworkConfig;
import com.epam.campus.selenium.driverLayer.DriverConfig;
import com.epam.campus.selenium.driverLayer.DriverManager;
import com.epam.campus.selenium.driverLayer.factory.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public abstract class BaseTest {
    protected FrameworkConfig config;

    @BeforeMethod
    public void setUp() {
        config = ConfigLoader.load();

        DriverConfig driverConfig = new DriverConfig(
                config.getBrowserType(),
                config.getExecutionType().name()
        );

        WebDriver driver = DriverFactory.create(driverConfig);

        DriverManager.setDriver(driver);

    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
