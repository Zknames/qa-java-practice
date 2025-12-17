import org.example.pages.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;



public class SauceDemoTestSOFT {

    WebDriver driver;

    @BeforeMethod
        public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
    }

    @DataProvider(name = "loginData")
    public Object[][] createData() {
        return new Object[][]{
                {"standard_user", "secret_sauce"},
                {"locked_out_user", "secret_sauce"},
                {"problem_user", "secret_sauce"},
                {"performance_glitch_user", "secret_sauce"}
        };
    }

        @Test(dataProvider = "loginData")
        public void successfulLoginTest(String login, String password) {

            System.out.println("TESTING USER: " + login);
            SoftAssert softAssert = new SoftAssert();

            LoginPage loginPage = new LoginPage(driver);

            loginPage.enterUsername(login);
            loginPage.enterPassword(password);
            loginPage.clickLoginButton();

            // 4. Перевірка
            if (login.equals("locked_out_user")) {
                // Використовуємо метод сторінки, щоб дізнатися, чи є помилка
                softAssert.assertTrue(loginPage.isErrorDisplayed(), "Помилка не з'явилася!");

                // Використовуємо метод сторінки, щоб прочитати текст
                softAssert.assertTrue(loginPage.getErrorMessageText().contains("Sorry, this user has been locked out"),
                        "Текст помилки неправильний!");
            } else {
                // Тут перевіряємо URL через драйвер (це ок, бо URL не належить до елементів сторінки)
                softAssert.assertTrue(driver.getCurrentUrl().contains("inventory.html"),
                        "Юзер " + login + " не зміг увійти!");

            }

                softAssert.assertAll();
        }

            @AfterMethod
            public void tearDown () {
                driver.quit();
            }
        }

