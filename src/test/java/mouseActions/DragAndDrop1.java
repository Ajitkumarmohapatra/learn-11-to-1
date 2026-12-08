package mouseActions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DragAndDrop1 {

    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://testautomationpractice.blogspot.com/");

        // Locate source and target elements
        WebElement source = driver.findElement(By.id("draggable"));

        WebElement target = driver.findElement(By.id("droppable"));

        // Perform Drag and Drop
        Actions act = new Actions(driver);

       act.dragAndDrop(source, target).perform();
        
//        act.dragAndDrop(driver.findElement(By.xpath("//div[@class='ui-widget-content ui-draggable ui-draggable-handle' and @style='position: relative;']")),
//        		driver.findElement(By.xpath("//div[@id='droppable' and @class='ui-widget-header ui-droppable']")))
//        .build().perform();

        System.out.println("Drag and Drop Completed");

        Thread.sleep(3000);        

        driver.quit();
    }
}