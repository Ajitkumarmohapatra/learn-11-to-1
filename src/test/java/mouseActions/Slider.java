package mouseActions;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Slider {

    public static void main(String[] args) throws InterruptedException {
    	

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://vinothqaacademy.com/mouse-event/");
      WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(20));
        // Slider Handle
        WebElement slider = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='handle_max']")));
        // Actions Class
        Actions act = new Actions(driver);
        
        WebElement status = driver.findElement(By.id("sliderStatus"));
        
        String beforeClick = status.getText();
        System.out.println("status : "+beforeClick);
        

        // Move Slider Right
        act.clickAndHold(slider).moveByOffset(100, 0).release().perform();
        //moves the mouse 140 pixels to the right (x = 140) and 0 pixels vertically (y = 0), dragging the handle along with it.
        System.out.println("Slider moved successfully");
        Thread.sleep(2000);

        String afterClick = status.getText();

        System.out.println("Status : " + afterClick);

        if(!beforeClick.equals(afterClick))
        {
            System.out.println("Slider Moved Successfully");
        }
        else
        {
            System.out.println("Slider Not Moved yet.");
        }

       driver.quit();
    }
}
