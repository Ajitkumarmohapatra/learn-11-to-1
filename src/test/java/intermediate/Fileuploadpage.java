package intermediate;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Fileuploadpage {
	public static void main(String[]args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver= new ChromeDriver();
		driver.get("https://practice.expandtesting.com/upload");
		driver.manage().window().maximize();
		Thread .sleep(3000);
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		// Step 1: Locate file input
        WebElement fileInput = driver.findElement(By.xpath("//input[@id='fileInput']"));

        // Step 2: Upload file (IMPORTANT: Absolute path)
        fileInput.sendKeys("C:\\Users\\AJIT KUMAR\\Downloads\\New Text Document.txt");
        Thread .sleep(3000);
        // Step 3: Click Upload button
        WebElement ele = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='fileSubmit']")));
        	
        ele.submit();
        Thread .sleep(3000);
        System.out.println("File uploaded successfully");
        driver.close();
	}
}
