import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FirstTest {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        // 1. Відкриваємо Вікіпедію (українську версію)
        driver.get("https://uk.wikipedia.org/");

        // 2. Знаходимо поле пошуку
        // На Вікіпедії це поле має ім'я "search" (на Google було "q")
        WebElement searchField = driver.findElement(By.name("search"));

        // 3. Вводимо слово "Java"
        searchField.sendKeys("Ukraine");

        // 4. Натискаємо Enter
        searchField.submit();

        // 5. Чекаємо трохи (хоча тут це вже не обов'язково для роботи)
        Thread.sleep(2000);

        // Я закоментував команду закриття, щоб браузер залишився відкритим
        // і ти побачив відкриту статтю про Java
        // driver.quit();
    }
}
