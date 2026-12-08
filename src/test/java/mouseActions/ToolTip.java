package mouseActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ToolTip{

    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://vinothqaacademy.com/mouse-event/");

        // Locate Hover Button
        WebElement hoverBtn =driver.findElement(By.id("tooltipTarget"));

        // Mouse Hover
        Actions act = new Actions(driver);

        act.moveToElement(hoverBtn).perform();

        // Capture Status
        WebElement status =driver.findElement(By.id("tooltipStatus"));

        String actualStatus = status.getText();

        System.out.println("Status after hover  : " + actualStatus);

        // Validation
        if(actualStatus.contains("Tooltip"))
        {
            System.out.println("PASS");
        }
        else
        {
            System.out.println("FAIL");
        }

        driver.quit();
    }
}
