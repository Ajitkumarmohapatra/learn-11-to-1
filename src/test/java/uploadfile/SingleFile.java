package uploadfile;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SingleFile {
	public static void main(String[] args) throws Exception {
		 WebDriverManager.chromedriver().setup();
	        WebDriver driver = new ChromeDriver();

	        driver.manage().window().maximize();

	        driver.get("https://testautomationpractice.blogspot.com/");

	        // Upload single file
	        WebElement upd = driver.findElement(By.xpath("//input[@type='file']"));

	        upd.sendKeys("C:\\Users\\AJIT KUMAR\\Downloads\\sample1.txt");

	        // Click Upload Single File button
	        driver.findElement(By.xpath("//button[text()='Upload Single File']")).click();
	        
	       Thread.sleep(3000);	        
	     // Validation
	        String uploadedText = driver.findElement(
	                By.id("singleFileStatus"))
	                .getText();

	        System.out.println(uploadedText);

	        System.out.println("File Uploaded Successfully");
	        
	}
}
