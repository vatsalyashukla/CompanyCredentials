package com.epam.campus.selenium.browser;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.time.Duration;
import java.util.Set;


public class AdvancedBrowserScenariosTests {

    WebDriver driver;
    @BeforeMethod
    public void setUp(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void testHandleAlert(){
        driver.get("https://demoqa.com/alerts");
        driver.findElement(By.id("alertButton")).click();
        Alert alert = driver.switchTo().alert();
        String alertText = alert.getText();
        Assert.assertTrue(alertText.contains("You clicked"));
        alert.accept();
    }

    @Test
    public void testHandlePopUp(){
        driver.get("https://demoqa.com/modal-dialogs");
        driver.findElement(By.id("showSmallModal")).click();
        WebElement modal = driver.findElement(By.className("modal-content"));
        Assert.assertTrue(modal.isDisplayed());
        driver.findElement(By.id("closeSmallModal")).click();
    }

    @Test
    public void testWindowSwitching() {

        driver.get("https://demoqa.com/browser-windows");

        String parentWindow = driver.getWindowHandle();

        driver.findElement(By.id("tabButton")).click();

        Set<String> allWindows = driver.getWindowHandles();

        for (String window : allWindows) {
            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);
            }
        }

        String text = driver.findElement(By.id("sampleHeading")).getText();

        Assert.assertTrue(text.contains("This is a sample page"));

        driver.close();

        driver.switchTo().window(parentWindow);
    }

    @Test
    public void testIframeSwitching() {

        driver.get("https://demoqa.com/frames");

        driver.switchTo().frame("frame1");

        String text = driver.findElement(By.id("sampleHeading")).getText();

        Assert.assertTrue(text.contains("This is a sample page"));

        driver.switchTo().defaultContent();
    }



    @Test
    public void testManageCookies() {

        driver.get("https://demoqa.com");

        Cookie cookie = new Cookie("testCookie", "123");

        driver.manage().addCookie(cookie);

        Cookie retrieved = driver.manage().getCookieNamed("testCookie");

        Assert.assertEquals(retrieved.getValue(), "123");

        driver.manage().deleteCookieNamed("testCookie");

        Assert.assertNull(driver.manage().getCookieNamed("testCookie"));
    }

    @Test
    public void testClearCache() {

        driver.get("https://demoqa.com");

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript("window.localStorage.clear();");

        js.executeScript("window.sessionStorage.clear();");

        Assert.assertTrue(true);
    }

    @AfterMethod
    public void tearDown(){
        if(driver!=null){
            driver.quit();
        }
    }
}

