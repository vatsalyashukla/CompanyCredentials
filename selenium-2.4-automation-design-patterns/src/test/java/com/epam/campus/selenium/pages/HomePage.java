package com.epam.campus.selenium.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {
    WebDriver driver;

    public HomePage(WebDriver driver){
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ✅ Stable element (Profile heading)
    @FindBy(xpath = "//div[text()='Profile']")
    private WebElement profileHeader;

    // ✅ Reliable validation method
    public boolean isProfilePageLoaded(){
        return new WebDriverWait(driver, Duration.ofSeconds(15))
                .until(ExpectedConditions.visibilityOf(profileHeader))
                .isDisplayed();
    }
}