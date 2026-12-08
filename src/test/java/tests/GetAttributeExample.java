package tests;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetAttributeExample {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com");

        // Locate search box
        WebElement searchBox = driver.findElement(By.name("q"));

        // Enter text
        searchBox.sendKeys("Selenium");

        // Get value using attribute
        String value = searchBox.getAttribute("value");

        System.out.println("Entered Text: " + value);

        driver.quit();
    }
}
