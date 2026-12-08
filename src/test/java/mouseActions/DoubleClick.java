package mouseActions;



import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DoubleClick {

    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://testautomationpractice.blogspot.com/");

        // Locate Copy Text button
        WebElement copyBtn =driver.findElement(By.xpath("//button[text()='Copy Text']"));

        // Create Actions object
        Actions act = new Actions(driver);

        // Double click on button
        act.doubleClick(copyBtn).perform();

        // Capture values from both fields
        String field1 =driver.findElement(By.id("field1")).getAttribute("value");

        String field2 =driver.findElement(By.id("field2")).getAttribute("value");

        System.out.println("1st edit box value is " + field1);
        System.out.println("2nd edit box  Value is " + field2);

        // Validation
        if(field1.equals(field2))
        {
            System.out.println(" copy successfully");
        }
        else
        {
            System.out.println("not copied");
        }

      //  driver.quit();
    }
}
