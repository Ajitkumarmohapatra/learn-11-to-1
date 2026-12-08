package seleniumm;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import java.time.Duration;

public class FluentWaitButton {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");

        Wait<WebDriver> fluentWait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(30))
                .pollingEvery(Duration.ofMillis(500))
                .ignoring(NoSuchElementException.class);

        //  Find and click START button
        WebElement startButton = fluentWait.until(d ->
                d.findElement(By.xpath("//button[text()='START']"))
        );
        System.out.println("START button found: " + startButton.getText());
        startButton.click();
        System.out.println("Clicked START button");

        //  Wait specifically for STOP button inside Dynamic Button section
        // Scoped to the div that contains the Dynamic Button only
        WebElement stopButton = fluentWait.until(d -> {
            WebElement btn = d.findElement(By.xpath("//button[text()='STOP']"));
            System.out.println("Polling... button text = " + btn.getText());
            return btn.isDisplayed() ? btn : null;
        });

        System.out.println("Button changed to: " + stopButton.getText());
        System.out.println(" Fluent Wait worked correctly!");

        driver.quit();
    }
}