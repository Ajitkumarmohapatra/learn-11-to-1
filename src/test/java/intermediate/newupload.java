package intermediate;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class newupload {
	public static void main(String[]args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		driver.get("https://practice.expandtesting.com/upload");
		driver.manage().window().maximize();
		Thread.sleep(3000);
	//	WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement fileinput= driver.findElement(By.xpath("//input[@id='fileInput']"));
		Thread.sleep(3000);
		fileinput.sendKeys("C:\\Users\\AJIT KUMAR\\Downloads\\Resume_Ajit_Kumar.docx");
		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[@id='fileSubmit']")).submit();
		System.out.println("successsfully uploaded ...");
		
		 WebElement successMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(
	                        By.xpath("//h1[contains(text(),'File Uploaded!')]")));
	              
	        

	        if (successMessage.isDisplayed()) {
	            System.out.println("PASS: File Uploaded! message is displayed.");
	        } else {
	            System.out.println("FAIL: File Uploaded! message is not displayed.");
	        }
		
		//driver.close();
	}

}
