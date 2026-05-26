package com.epam.campus.selenium.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "userName")
    WebElement usernameInput;

    @FindBy(id = "password")
    WebElement passwordInput;

    @FindBy(id = "login")
    WebElement loginButton;

    // Enter username
    public void enterUsername(String user) {
        usernameInput.sendKeys(user);
    }

    // Enter password
    public void enterPassword(String pass) {
        passwordInput.sendKeys(pass);
    }

    // Click login
    public void clickLogin() {
        loginButton.click();
    }

    // Complete login action (MAIN METHOD)
    public void login(String username, String password) {
        usernameInput.clear();
        usernameInput.sendKeys(username);

        passwordInput.clear();
        passwordInput.sendKeys(password);

        loginButton.click();
    }
}