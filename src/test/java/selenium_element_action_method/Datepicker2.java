package selenium_element_action_method;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Datepicker2 {

    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");       
        driver.findElement(By.id("txtDate")).click();
        Select month = new Select(driver.findElement(By.className("ui-datepicker-month")));

        month.selectByVisibleText("Apr");

        // Select Year
        Select year = new Select(driver.findElement(By.className("ui-datepicker-year")));

        year.selectByVisibleText("2025");

        // Select Day 1
        driver.findElement(By.linkText("8")).click();     
        System.out.println("pass");
        Thread.sleep(5000);

      // driver.quit();
    }
}
