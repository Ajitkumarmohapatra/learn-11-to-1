package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Browsermethods {
	
	@Test
	public void run() throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://parabank.parasoft.com/");
		Thread.sleep(3000);
	//	System.out.println(driver.getCurrentUrl()); // it returns current url
		Thread.sleep(3000);
	//	System.out.println(driver.getTitle());
		System.out.println(driver.getPageSource()); // it returns backend html code 
		
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		driver.findElement(By.linkText("Register")).click();
		
		driver.findElement(By.xpath("//input[@id='customer.firstName']")).sendKeys("kishore");
		driver.findElement(By.xpath("//input[@id='customer.lastName']")).sendKeys("ramane");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//input[@id='customer.lastName']")).clear();
		driver.close();
		// navigational methods 
	/*	
		driver.navigate().to("https://www.cleartrip.com/");
		Thread.sleep(3000);
		driver.navigate().back();
		Thread.sleep(3000);
		driver.navigate().refresh();
		Thread.sleep(3000);
			//	driver.quit();
		*/
		
		
	}
}
