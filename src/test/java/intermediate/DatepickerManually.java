package intermediate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DatepickerManually {
    public static void main(String[] args) throws Exception {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://www.tutorialspoint.com/selenium/practice/date-picker.php");

        // Click input field
        WebElement ele=driver.findElement(By.id("datetimepicker1"));
        ele.click();
        
        Thread.sleep(2000);
        // Click month dropdown
        driver.findElement(By.xpath("//select[@class='flatpickr-monthDropdown-months']")).click();
        // Select January
        driver.findElement(By.xpath("//option[text()='January']")).click();
        Thread.sleep(3000);

        // Click year input
        driver.findElement(By.xpath("//input[@class='numInput cur-year']")).clear();
        driver.findElement(By.xpath("//input[@class='numInput cur-year']")).sendKeys("2026");

        Thread.sleep(1000);

        // Select date 1
        driver.findElement(By.xpath("//span[text()='1']")).click();
        System.out.println("successfully select the calender");
        
        String actual = ele.getAttribute("value");
       System.out.println(actual);

        if (actual.startsWith("2026-01-01")) {
            System.out.println("PASS");
        } else {
            System.out.println("FAIL  " + actual);
        }

        driver.close();
    }
}