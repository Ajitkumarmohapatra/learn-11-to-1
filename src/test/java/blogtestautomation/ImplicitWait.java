package blogtestautomation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitWait {
	public static void main(String[]args) throws Exception {
		WebDriver driver=new ChromeDriver();
		
	        // Implicit Wait
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        driver.get("https://testautomationpractice.blogspot.com/");
	        driver.manage().window().maximize();
	        driver.close();
	        
	        WebElement name =driver.findElement(By.id("name"));
	        
	        

	        name.sendKeys("**");
	        Thread.sleep(3000);

	        String value = name.getAttribute("value");

	        System.out.println(value);
	        driver.close();
	}

}
