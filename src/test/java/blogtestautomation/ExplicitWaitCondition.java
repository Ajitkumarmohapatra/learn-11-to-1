package blogtestautomation;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWaitCondition {
	 public static void main(String[] args) {

	        // Launch Browser
	        WebDriver driver = new ChromeDriver();

	        // Open Application
	        driver.get("https://testautomationpractice.blogspot.com/");

	        // Maximize Browser
	        driver.manage().window().maximize();

	        // Create Explicit Wait Object
	        WebDriverWait wait =  new WebDriverWait(driver, Duration.ofSeconds(10));
	        
	        // visibilityOfElementLocated() //
	        // Wait until text box visible

	        WebElement name = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(By.id("name")));

	        name.sendKeys("Ajit kumar");

	        String value = name.getAttribute("value");

	        System.out.println("Entered Name : " + value);
	        
	        // elementToBeClickable()
	        // Wait until button is clickable

	        WebElement startButton = wait.until(ExpectedConditions.elementToBeClickable( By.xpath("//button[text()='START']")));

	        startButton.click();
	        System.out.println("START button clicked");
	        
	        // textToBePresent InElementValue()
	        // Verify typed text

	        wait.until(
	        ExpectedConditions.textToBePresentInElementValue(By.id("name"),"Ajit kumar"));

	        System.out.println("Text verified inside textbox");

	        // titleContains()
	        // Verify page title

	        wait.until(
	        ExpectedConditions.titleContains("Automation")
	        );

	        System.out.println("Title contains Automation");
	       
	        // Close Browser
	        driver.close();
}
}
