package mouseActions;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import java.time.Duration;
import java.util.List;

public class MouseHovervalue {

    public static void main(String[] args) throws InterruptedException {

        // 1. Launch Chrome browser
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

      
        driver.get("https://testautomationpractice.blogspot.com/");

      
        WebElement pointMeBtn = driver.findElement(By.xpath("//button[text()='Point Me']"));

       
        ((org.openqa.selenium.interactions.Locatable)pointMeBtn).getCoordinates().inViewPort();

        Thread.sleep(3000);

        //  Perform Mouse Hover
        Actions actions = new Actions(driver);
        actions.moveToElement(pointMeBtn).perform();

        System.out.println("Mouse hovered over Point Me button");
        Thread.sleep(4000); 

        //  Capture and print dropdown items
        List<WebElement> dropdownItems = driver.findElements(By.xpath("//div[@class='dropdown-content']//a"));

        System.out.println("Total dropdown options: " + dropdownItems.size());
        System.out.println("Dropdown options are:");

        for (WebElement item : dropdownItems) {
            System.out.println(" - " + item.getText());
        }

        // 7. Close browser
        Thread.sleep(2000);
      //  driver.quit();
    }
}
