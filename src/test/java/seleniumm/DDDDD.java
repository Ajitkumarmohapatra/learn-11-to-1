package seleniumm;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DDDDD {
	public static void main(String[]args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver= new ChromeDriver();
		driver.get("https://parabank.parasoft.com/parabank/index.htm");
		
		driver.findElement(By.name("username")).sendKeys("Ajit");
		
		driver.findElement(By.name("password")).sendKeys("password");
		Thread.sleep(3000);
		driver.findElement(By.className("button")).click();
	}

}
