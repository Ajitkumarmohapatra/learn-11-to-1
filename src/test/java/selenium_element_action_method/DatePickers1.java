package selenium_element_action_method;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DatePickers1 {

    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");
        // Open Date Picker
        driver.findElement(By.id("datepicker")).click();
        // Navigate to April 2025
        while (true) {
            String month = driver.findElement(By.className("ui-datepicker-month")).getText();
            String year = driver.findElement(By.className("ui-datepicker-year")).getText();
            if (month.equals("April") && year.equals("2025")) {
                break;
            }
            driver.findElement(By.xpath("//a[@title='Prev']")).click();
            Thread.sleep(300);
        }
        // Select Day 1
        WebElement day = driver.findElement(
                By.xpath("//a[@data-date='2']"));
        day.click();
        Thread.sleep(5000);
     //   driver.quit();
    }
}
