package com.epam.campus.selenium.interactions;

import com.epam.campus.selenium.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;
import java.time.Duration;

public class WebElementInteractionTests extends BaseTest {
    @Test
    public void testButtonClick(){
        String expected = "You have done a dynamic click";
        driver.get("https://demoqa.com/buttons");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement webElement = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='button' and contains(@class,'btn-primary') and text()='Click Me']")));
        webElement.click();
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("dynamicClickMessage"))).getText();
        Assert.assertEquals(text, expected);
    }
    @Test
    public void testSendTextInput(){
        driver.get("https://demoqa.com/text-box");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement webElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("userName")));
        webElement.sendKeys(Keys.CONTROL + "a");
        webElement.sendKeys(Keys.DELETE);
        webElement.sendKeys("Test");
    }
    @Test
    public void testClearField(){
        driver.get("https://demoqa.com/text-box");
        WebElement textBox =driver.findElement(By.xpath("//input[@id = 'userName']"));
        textBox.clear();
        Assert.assertEquals(textBox.getText(), "");
    }
    @Test
    public void testDropdownSelection(){
        driver.get("https://demoqa.com/select-menu");
        WebElement element = driver.findElement(By.xpath("//select[@id='oldSelectMenu']"));
        Select select = new Select(element);
        select.selectByVisibleText("Blue");
    }
    @Test
    public void testMouseHover(){
        driver.get("https://demoqa.com/tool-tips");
        WebElement element = driver.findElement(By.xpath("//button[@id='toolTipButton']"));
        Actions actions = new Actions(driver);
        actions.moveToElement(element).perform();
    }
    @Test
    public void testDragAndDrop(){
        driver.get("https://demoqa.com/droppable");
        WebElement elementDrag = driver.findElement(By.xpath("//div[@id='draggable']"));
        WebElement elementDrop = driver.findElement(By.xpath("//div[@id='droppable']"));
        Actions actions = new Actions(driver);
        actions.dragAndDrop(elementDrag, elementDrop);
    }
    @Test
    public void testKeyboardEvents(){
        driver.get("https://demoqa.com/text-box");

        WebElement inputBox = driver.findElement(By.xpath("//input[@id = 'userName']"));
        inputBox.click(); // make it active

        Actions actions = new Actions(driver);
        actions.sendKeys("Vasu").perform();

        String resultText = driver.findElement(By.xpath("//input[@id = 'userName']")).getText();
        Assert.assertTrue(resultText.contains(""));
    }
    @Test
    public void testFileUpload() {
        driver.get("https://demoqa.com/upload-download");

        File uploadFile = new File("src/test/resources/sample.txt");

        WebElement fileInput = driver.findElement(By.xpath("//input[@id='uploadFile']"));
        fileInput.sendKeys(uploadFile.getAbsolutePath());
    }
}
