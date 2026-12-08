package tests;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetTextExample {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.google.com");

        // Locate Google Search button
        WebElement searchBtn = driver.findElement(By.name("btnK"));

        // Get visible text
        String text = searchBtn.getText();

        System.out.println("Button Text: " + text);

        driver.quit();
    }
}