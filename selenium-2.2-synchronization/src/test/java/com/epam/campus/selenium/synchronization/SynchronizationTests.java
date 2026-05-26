package com.epam.campus.selenium.synchronization;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.NoSuchElementException;

public class SynchronizationTests {
    WebDriver driver;

    @BeforeMethod
    public void setUp(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void testWithImplicitWait(){
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://demoqa.com/dynamic-properties");
        WebElement button  = driver.findElement(By.id("visibleAfter"));
        Assert.assertTrue(button.isDisplayed());
    }


    @Test
    public void testWithExplicitWait(){
        driver.get("https://demoqa.com/dynamic-properties");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement button = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("visibleAfter"))
        );

        Assert.assertTrue(button.isDisplayed());
    }

    @Test
    public void testWithFluentWait() {

        driver.get("https://demoqa.com/dynamic-properties");

        Wait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(15))
                .pollingEvery(Duration.ofSeconds(1))
                .ignoring(NoSuchElementException.class);

        WebElement button = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("visibleAfter"))
        );

        Assert.assertTrue(button.isDisplayed());
    }

    @Test
    public void testDynamicPageUpdates() {

        driver.get("https://demoqa.com/progress-bar");

        driver.findElement(By.id("startStopButton")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        Boolean progress = wait.until(
                ExpectedConditions.textToBePresentInElementLocated(
                        By.className("progress-bar"), "100%"
                )
        );

        WebElement progressBar = driver.findElement(By.className("progress-bar"));

        Assert.assertTrue(progressBar.getText().contains("100%"));
    }

    @AfterMethod
    public void tearDown(){
        if(driver != null){
            driver.quit();
        }
    }
}
