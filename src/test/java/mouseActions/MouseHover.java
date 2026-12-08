package mouseActions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHover {

    public static void main(String[] args) throws InterruptedException {

        // Launch Chrome browser
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
   
        driver.get("https://testautomationpractice.blogspot.com/"); 
        WebElement forScroll = driver.findElement(By.xpath("//h2[text()='Double Click']"));
        WebElement pointMe = driver.findElement(By.xpath("//button[text()='Point Me']"));
        
        
        ((org.openqa.selenium.interactions.Locatable)forScroll).getCoordinates().inViewPort();

        Thread.sleep(3000);
        Actions actions = new Actions(driver);
        actions.moveToElement(pointMe).perform();

        System.out.println("Mouse hovered over Point Me button");
    
        Thread.sleep(3000);
        
    //   driver.quit();
    }
}