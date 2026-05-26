package com.epam.campus.selenium;

import com.epam.campus.selenium.driverLayer.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

@Test
public class BrowserTests extends BaseTest{

    @Test
    public void testBasicBrowserAction()
    {
        WebDriver driver = DriverManager.getDriver();
        driver.get(config.getBaseUrl());

        Assert.assertEquals(driver.getCurrentUrl(), config.getBaseUrl());
    }
}
