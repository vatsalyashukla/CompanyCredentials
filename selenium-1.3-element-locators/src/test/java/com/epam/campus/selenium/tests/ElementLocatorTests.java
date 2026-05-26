package com.epam.campus.selenium.tests;

import com.epam.campus.selenium.BaseTest;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class ElementLocatorTests extends BaseTest {

    private WebDriverWait wait() {
        return new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void testById() {
        driver.get("https://demoqa.com/text-box");

        WebElement username = wait().until(
                ExpectedConditions.visibilityOfElementLocated(By.id("userName")));
        username.sendKeys("Vasu");

        Assert.assertEquals(username.getAttribute("value"), "Vasu");
    }

    @Test
    public void testByName() {
        driver.get("https://demoqa.com/automation-practice-form");

        WebElement firstName = wait().until(
                ExpectedConditions.visibilityOfElementLocated(By.name("firstName")));
        firstName.sendKeys("Vasu");

        Assert.assertEquals(firstName.getAttribute("value"), "Vasu");
    }

    @Test
    public void testByClassName() {
        driver.get("https://demoqa.com/text-box");

        WebElement input = wait().until(
                ExpectedConditions.visibilityOfElementLocated(By.className("mr-sm-2")));
        input.sendKeys("TestUser");

        Assert.assertTrue(input.isDisplayed());
    }

    @Test
    public void testByTagName() {
        driver.get("https://demoqa.com/text-box");

        WebElement heading = driver.findElement(By.tagName("h1"));
        Assert.assertEquals(heading.getText(), "Text Box");

        List<WebElement> inputs = driver.findElements(By.tagName("input"));
        Assert.assertTrue(inputs.size() > 0);
    }

    @Test
    public void testByLinkText() {
        driver.get("https://demoqa.com/elements");

        WebElement link = wait().until(
                ExpectedConditions.elementToBeClickable(By.linkText("Check Box")));
        link.click();

        Assert.assertTrue(driver.getCurrentUrl().contains("checkbox"));
    }

    @Test
    public void testByPartialLinkText() {
        driver.get("https://demoqa.com/elements");

        WebElement link = wait().until(
                ExpectedConditions.elementToBeClickable(By.partialLinkText("Check")));
        link.click();

        Assert.assertTrue(driver.getCurrentUrl().contains("checkbox"));
    }

    @Test
    public void testByXPath() {
        driver.get("https://demoqa.com/text-box");

        // Absolute XPath (not recommended but demonstrated)
        WebElement username = driver.findElement(By.xpath("/html/body/div/div/div/div[2]/div[2]/div[1]/form/div[1]/div[2]/input"));
        username.sendKeys("Vasu");

        // Relative XPath with attribute
        driver.findElement(By.xpath("//input[@id='userEmail']")).sendKeys("vasu@test.com");

        // XPath contains()
        driver.findElement(By.xpath("//textarea[contains(@id,'current')]")).sendKeys("Hyderabad");

        // XPath starts-with()
        driver.findElement(By.xpath("//textarea[starts-with(@id,'permanent')]")).sendKeys("India");

        // Parent-child navigation
        WebElement parent = driver.findElement(By.xpath("//div[@class='form-group']"));
        Assert.assertTrue(parent.isDisplayed());
    }

    @Test
    public void testByCssSelector() {
        driver.get("https://demoqa.com/text-box");

        // ID selector
        driver.findElement(By.cssSelector("#userName")).sendKeys("Vasu");

        // Class selector
        driver.findElement(By.cssSelector(".mr-sm-2")).sendKeys("Test");

        // Attribute selector
        driver.findElement(By.cssSelector("input[placeholder='name@example.com']")).sendKeys("vasu@test.com");

        // Child selector
        WebElement form = driver.findElement(By.cssSelector("form > div"));
        Assert.assertTrue(form.isDisplayed());

        // Adjacent sibling selector
        WebElement label = driver.findElement(By.cssSelector("label + input"));
        Assert.assertTrue(label.isDisplayed());
    }
}
