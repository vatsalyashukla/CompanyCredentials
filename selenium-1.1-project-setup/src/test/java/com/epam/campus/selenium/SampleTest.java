package com.epam.campus.selenium;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class SampleTest {
    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
    }

    @Test
    public void testGoogleHomePage() {

        driver.get("https://www.google.com");
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//
//        WebElement element = wait.until(
//                ExpectedConditions.elementToBeClickable(By.id("searchBox"))
//        );
//        element.sendKeys(Keys.CONTROL + "a");
//        element.sendKeys(Keys.DELETE);
//        element.sendKeys("iPhone");
//        element.sendKeys(Keys.ENTER);
//        element =wait.until(
//                ExpectedConditions.elementToBeClickable(By.id("searchBtn"))
//        );
//        element.click();
//
//        Actions actions = new Actions(driver);
//        actions.moveToElement(element).perform();
//        actions.clickAndHold(driver.findElement(By.id("searchBtn"))).
//                .moveToElement(driver.findElement(By.id("sdfs")))
//                .release()
//                .perform();
//        ChromeOptions options = new ChromeOptions();
//
//        Map<String, Object> prefs = new HashMap<>();
//        prefs.put("download.default_directory", "C:\\downloads");
//
//        options.setExperimentalOption("prefs", prefs);
//        ((JavascriptExecutor)driver)
//                .executeScript("arguments[0].scrollIntoView(true);", element);
////        use WebDriverWait for most cases
////        use FluentWait for dynamic/stale elements
//
//        element.click();


        String actualTitle = driver.getTitle();
        String expectedTitle = "Google";
        Assert.assertEquals(actualTitle, expectedTitle, "Page title does not match!");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
