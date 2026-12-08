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

public class Slider2 {

    public static void main(String[] args) throws InterruptedException {

        // Setup ChromeDriver
        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();

        // Maximize browser
        driver.manage().window().maximize();

        // Open website
        driver.get("https://vinothqaacademy.com/mouse-event/");

        // Explicit wait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // Locate the second handle_max element
        WebElement slider = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[@id='handle_max']")
                )
        );

        // Locate status
        WebElement status = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("sliderStatus")
                )
        );

        // Capture value before moving
        String before = status.getText();

        System.out.println("Before Slider Movement: " + before);

        // Create Actions object
        Actions act = new Actions(driver);

        // Drag slider to the right
        act.clickAndHold(slider)
           .moveByOffset(200, 0)
           .release()
           .perform();

        // Wait for UI update
        Thread.sleep(1000);

        // Capture value after moving
        String after = status.getText();

        System.out.println("After Slider Movement: " + after);

        // Validate slider movement
        if (!before.equals(after)) {
            System.out.println("Slider moved successfully.");
        } else {
            System.out.println("Slider did not move.");
        }

   //     driver.quit();
    }
}