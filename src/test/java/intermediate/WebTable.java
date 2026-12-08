package intermediate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTable {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.tutorialspoint.com/selenium/practice/webtables.php");

        // Click Add button
        driver.findElement(By.xpath("//button[text()='Add']")).click();

        Thread.sleep(3000);

        // Fill form
        driver.findElement(By.id("firstname")).sendKeys("Ajit");
        driver.findElement(By.id("lastname")).sendKeys("Kumar");
        driver.findElement(By.id("email")).sendKeys("ajit@test.com");
        driver.findElement(By.id("age")).sendKeys("2500");
        driver.findElement(By.id("salary")).sendKeys("500006564589754512321");
        driver.findElement(By.id("deparment")).sendKeys("QA");

        // Submit form
        driver.findElement(By.xpath("//input[@value='Login']")).click();
        Thread.sleep(3000);

        System.out.println("success");

        Thread.sleep(2000);

        driver.quit();
    }
}