package tests;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class EditableAlert {

    public static void main(String[] args) throws Exception {

        // Launch browser
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Open URL
        driver.get("https://www.tutorialspoint.com/selenium/practice/alerts.php");
        driver.findElement(By.xpath("//button[@onclick='myPromp()']")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
   //     System.out.println("Alert Message: " + alert.getText());
        alert.sendKeys("Ankil");
        Thread.sleep(3000);
        System.out.println("pass");

        alert.accept();

        // Capture result text from page
       // String result = driver.findElement(By.id("demo")).getText();

        // Close browser
        driver.quit();
    }
}