package selenium_element_action_method;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DynamicCalender {

    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://testautomationpractice.blogspot.com/");

        // Open Date Picker
        driver.findElement(By.id("datepicker")).click();

        // Navigate to April 2025
        while (true) {

            String month = driver.findElement( By.className("ui-datepicker-month")).getText();

            String year = driver.findElement(By.className("ui-datepicker-year")).getText();

            if (month.equals("April") && year.equals("2025")) {
                break;
            }

            driver.findElement(By.xpath("//a[@title='Prev']")).click();

            Thread.sleep(300);
        }

        // Select Day 1
        WebElement day = driver.findElement(By.xpath("//table[@class='ui-datepicker-calendar']//a[text()='1']"));

        day.click();

        Thread.sleep(2000);

        // Print selected date
        String selectedDate =driver.findElement(By.id("datepicker")).getAttribute("value");

        System.out.println("Selected Date : " + selectedDate);

        Thread.sleep(5000);

        driver.quit();
    }
}