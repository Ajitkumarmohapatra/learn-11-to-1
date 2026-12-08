package seleniumm;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ExpliciWaitConditions {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Open Google
        driver.get("https://www.google.com");

        // 1. visibilityOfElementLocated
        WebElement searchBox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("q"))
        );

        // Type in search box
        searchBox.sendKeys("Selenium WebDriver");
        searchBox.submit();

        // 2. titleContains
        wait.until(ExpectedConditions.titleContains("Selenium WebDriver"));

        // 3. presenceOfElementLocated
        wait.until(
                ExpectedConditions.presenceOfElementLocated(By.id("search"))
        );
        System.out.println("Clicked first search result successfully");

        driver.quit();
    }
}
