package com.epam.campus.selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
    protected WebDriver driver;
    @BeforeMethod
    public void beforeMethod() {
        driver = new EdgeDriver();
    }
    @AfterMethod
    public void afterMethod() {
        driver.quit();
        driver = null;
    }
}
