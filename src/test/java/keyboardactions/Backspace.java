package keyboardactions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Backspace {
	public static void main(String[]args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://parabank.parasoft.com/parabank/register.htm");
		
		Actions action=new Actions(driver);
		driver.findElement(By.xpath("//input[@id='customer.firstName']")).click();
		action.sendKeys("chiks").perform();
		Thread.sleep(3000);
		action.sendKeys(Keys.BACK_SPACE).perform();
		Thread.sleep(3000);
		action.sendKeys(Keys.ARROW_LEFT).perform();
		Thread.sleep(3000);
		action.sendKeys(Keys.DELETE).perform();
		Thread.sleep(3000);
		action.sendKeys(Keys.HOME).perform();
		action.sendKeys(Keys.DELETE).perform();
		Thread.sleep(2000);
		action.sendKeys(Keys.END).perform();
//		
	}

}
