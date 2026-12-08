package intermediate;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DatePickers {
    public static void main(String[] args) {

        String targetMonthYear = "January 2026";
        String targetDate = "1";

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.tutorialspoint.com/selenium/practice/date-picker.php");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Click date field
        driver.findElement(By.id("datetimepicker1")).click();

        // WAIT until calendar is visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("datepicker[2]")));

        // Loop until correct month-year
        while (true) {

            WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//th[contains(@class,'datepicker-switch')]")));

            String current = header.getText();

            if (current.equals(targetMonthYear)) {
                break;
            } else {
                // Click next
                driver.findElement(By.xpath("//th[contains(@class,'next')]")).click();
            }
        }

        // Select date
        driver.findElement(By.xpath("//td[not(contains(@class,'old')) and text()='" + targetDate + "']")).click();
    }
}


