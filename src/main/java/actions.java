import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.Keys;

public class actions {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com/?sa=X&ved=0ahUKEwiIhZa30JuLAxURzTgGHXE1AQwQOwgC");

        WebElement inputField = driver.findElement(By.id("inputFieldId"));

        Actions actions = new Actions(driver);
        actions.click(inputField)
               .keyDown(Keys.SHIFT)
               .sendKeys("hello")
               .keyUp(Keys.SHIFT)
               .perform();

        driver.quit();
    }
}
