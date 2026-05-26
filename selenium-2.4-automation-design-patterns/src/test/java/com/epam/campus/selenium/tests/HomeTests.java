package com.epam.campus.selenium.tests;

import com.epam.campus.selenium.pages.HomePage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


public class HomeTests {
    WebDriver driver;
    HomePage homePage;

    @BeforeClass
    @Parameters("url")
    public void setUp(String url){
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get(url);

        homePage = new HomePage(driver);

    }

    @Test
    public void testHomePageLoaded() {


        driver.get("https://demoqa.com/profile");

        // ✅ Validate page loaded
        Assert.assertTrue(driver.getCurrentUrl().contains("profile"),
                "Profile page not loaded");
    }

    @AfterClass
    public void tearDown(){
        driver.quit();
    }

}
