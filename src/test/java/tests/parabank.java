package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class parabank {
	
	@Test
	public void run() {
		WebDriverManager.chromedriver().setup();
		WebDriver driver= new ChromeDriver();
		driver.get("https://parabank.parasoft.com/parabank/index.htm?ConnType=JDBC");
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("user009");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("user009");
		driver.findElement(By.xpath("//input[@value='Log In']")).submit();
		WebElement overview = driver.findElement(By.xpath("//h1[normalize-space()='Accounts Overview']"));
		String text=overview.getText();
		System.out.println(text);
		
	}
	
}
