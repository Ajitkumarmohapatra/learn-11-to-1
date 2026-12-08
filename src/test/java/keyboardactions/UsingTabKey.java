package keyboardactions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class UsingTabKey {
	public static void main(String[] args) throws Exception {
		
		  WebDriver driver = new ChromeDriver();

	        driver.get("https://testautomationpractice.blogspot.com/");
	        driver.manage().window().maximize();
		
		Actions act =new Actions(driver);
		driver.findElement(By.id("name")).sendKeys("Ajit");
		 act.sendKeys(Keys.TAB).perform();

	        act.sendKeys("ajit@gmail.com").perform();
	        act.sendKeys(Keys.BACK_SPACE).perform();
	        act.sendKeys(Keys.TAB).perform();
	        Thread.sleep(3000);
	        act.sendKeys("9853978470").perform();
	        act.sendKeys(Keys.TAB).perform();
	       
	        act.sendKeys("chik").perform();
	        act.sendKeys(Keys.TAB).perform();
	        Thread.sleep(3000);
	        driver.close();
	        
	}
}
