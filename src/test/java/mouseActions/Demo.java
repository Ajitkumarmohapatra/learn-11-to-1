package mouseActions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Demo {

    public static void main(String[] args) throws InterruptedException {
    		WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

        // Hover on Point Me
        WebElement pointMe = driver.findElement(By.xpath("//button[text()='Point Me']"));

        Actions act = new Actions(driver);
        act.moveToElement(pointMe).perform();

        Thread.sleep(2000);

        // Capture dropdown values
        List<WebElement> options = driver.findElements(By.xpath("//div[@class='dropdown-content']//a"));
       
        

        for (WebElement opt : options) {
            System.out.println(opt.getText());
        }
        Thread.sleep(3000);
        // Click Laptops
        driver.findElement(By.xpath("//a[text()='Laptops']")).click();
        System.out.println("success");
        driver.close();
    }
}
