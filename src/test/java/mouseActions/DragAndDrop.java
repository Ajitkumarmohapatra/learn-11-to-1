package mouseActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DragAndDrop {

    public static void main(String[] args) throws Exception {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://vinothqaacademy.com/mouse-event/");

        WebElement drag =driver.findElement(By.id("dragItem"));

        WebElement drop = driver.findElement(By.id("dropZone"));

        Actions act = new Actions(driver);

        // Drag nd Drop
        act.dragAndDrop(drag, drop).perform();

        System.out.println("Drag and Drop Successful");
        
        
     // Capture Status
        WebElement status =driver.findElement(By.id("dragStatus"));

        String actualStatus = status.getText();

        System.out.println("Actual Status : " + actualStatus);

        // Validation
        if(actualStatus.contains("Dropped Successfully"))
        {
            System.out.println("Drag and Drop Successful");
        }
        else
        {
            System.out.println("Drag and Drop Failed");
        }
        Thread.sleep(6000);
        // Click Reset Button
      //  driver.findElement(By.xpath("//button[@id='resetBtn']")).click();
       act.click(driver.findElement(By.xpath("//button[@id='resetBtn']"))).perform();

        System.out.println("Reset Button Clicked");

        driver.quit();
    }
}
