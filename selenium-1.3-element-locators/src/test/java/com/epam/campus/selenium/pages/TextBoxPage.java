package com.epam.campus.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TextBoxPage extends BasePage {

    private By username = By.id("userName");
    private By email = By.id("userEmail");
    private By currentAddress = By.id("currentAddress");
    private By permanentAddress = By.id("permanentAddress");

    public TextBoxPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get("https://demoqa.com/text-box");
    }

    public void fillForm(String name, String mail, String currAddr, String permAddr) {
        type(username, name);
        type(email, mail);
        type(currentAddress, currAddr);
        type(permanentAddress, permAddr);
    }

    public String getEnteredUsername() {
        return getValue(username);
    }
}
