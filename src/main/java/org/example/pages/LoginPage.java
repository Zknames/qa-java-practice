package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    private WebDriver driver;


    @FindBy(id = "user-name")
    private WebElement usernameField;

    @FindBy(id = "password")
    private WebElement passwordField;


    @FindBy(css = "#login-button")
    private WebElement loginButton;


    @FindBy(css = "[data-test='error']")
    private WebElement errorMessage;



    public String getErrorMessageText() {
        return errorMessage.getText();
    }


    public boolean isErrorDisplayed() {
        return errorMessage.isDisplayed();
    }


    public LoginPage(WebDriver driver) {
        this.driver = driver;

        PageFactory.initElements(driver, this);
    }


    public void enterUsername(String username) {
        usernameField.clear(); // Звертаємося до елемента напряму
        usernameField.sendKeys(username);
    }

    public void enterPassword(String password) {
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    public void clickLoginButton() {
        loginButton.click();
    }
}

