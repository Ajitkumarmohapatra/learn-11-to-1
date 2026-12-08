package mouseActions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DragAndDrop2 {

    public static void main(String[] args) throws Exception {

        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://artoftesting.com/samplesiteforselenium");

        WebElement source = driver.findElement(By.xpath("//img[@src='https://artoftesting.com/wp-content/uploads/2019/12/drag-and-drop-demo.jpg']"));

        WebElement target = driver.findElement(By.id("targetDiv"));

        Actions act = new Actions(driver);
        Thread.sleep(3000);
        act.clickAndHold(source).moveToElement(target).release().build().perform();
          

        System.out.println("Drag and Drop Successful");

        Thread.sleep(3000);

        driver.quit();
    }
}
