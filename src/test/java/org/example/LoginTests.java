package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTests {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
    }

    @Test
    public void checkPageTitle() {
        String actualTitle = driver.getTitle();
        String expectedTitle = "Swag Labs";

        Assert.assertEquals(actualTitle, expectedTitle, "Заголовок сторінки не співпадає!");
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}



