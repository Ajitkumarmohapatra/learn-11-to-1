package selenium_alert;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class EditableAlert2 {
	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver= new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");	
		driver.findElement(By.xpath("//button[text()='Prompt Alert']")).click();

		Alert art = driver.switchTo().alert();

		System.out.println("Alert Message: " + art.getText());	
		art.sendKeys("Ajit");
		
		art.accept();
	//	art.dismiss(); for click cancel button 

		System.out.println("Name entered and OK button clicked");

		driver.close();
	}
}
