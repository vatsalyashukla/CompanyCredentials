package com.epam.campus.selenium.tests;

import com.epam.campus.selenium.pages.HomePage;
import com.epam.campus.selenium.pages.LoginPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTests {
    WebDriver driver;
    LoginPage loginPage;
    HomePage homePage;

    @BeforeClass
    @Parameters("url")
    public void setUp(String url){
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get(url);

        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
    }

    @Test
    public void testValidLogin() {

        driver.get("https://demoqa.com/login");

        loginPage.login("vedant123", "Password@123");


        new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.urlContains("profile"));

        System.out.println("Current URL: " + driver.getCurrentUrl());


        Assert.assertTrue(driver.getCurrentUrl().contains("profile"),
                "Login failed!");
    }

    @AfterClass
    public void tearDown(){
        driver.quit();
    }
}
