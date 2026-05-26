package com.epam.campus.selenium.tests;

import com.epam.campus.selenium.utils.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class BingTest {
    WebDriver driver;

    @BeforeMethod
    @Parameters("browser")
    public void setUp(String browser){
        driver = DriverFactory.getDriver(browser);
    }

    @Test
    public void openBing() throws InterruptedException {
        driver.get("https://www.bing.com");
        String title = driver.getTitle();

        System.out.println("Bing Title: " + title);
        Assert.assertTrue(driver.getTitle().contains("Bing"));


    }

    @AfterMethod
    public void tearDown(){
        driver.quit();
    }
}
