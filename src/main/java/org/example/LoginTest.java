package org.example;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");

        String actualTitle = driver.getTitle();
        String expectedText = "Swag Labs";

        if (actualTitle.contains(expectedText)) {
            System.out.println("✅ Тест пройдено! Заголовок правильний: " + actualTitle);
        } else {
            System.out.println("❌ Тест впав! Очікували '" + expectedText + "', але отримали: " + actualTitle);

            driver.quit();
        }
    }
}
