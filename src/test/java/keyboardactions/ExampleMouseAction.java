package keyboardactions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ExampleMouseAction {
	public WebDriver driver;
	
	@Test
	public void test() throws Exception {
		 WebDriverManager.chromedriver().setup();
	        WebDriver driver = new ChromeDriver();

	        driver.manage().window().maximize();
	        driver.get("https://parabank.parasoft.com/parabank/register.htm");

	        Actions action = new Actions(driver);

	        driver.findElement(By.id("customer.firstName")).click();

	        action.sendKeys("test1").perform();
	        action.sendKeys(Keys.TAB).perform();

	        action.sendKeys("test1").perform();
	        action.sendKeys(Keys.TAB).perform();

	        action.sendKeys("test1").perform();
	        action.sendKeys(Keys.TAB).perform();

	        action.sendKeys("test1").perform();
	        action.sendKeys(Keys.TAB).perform();

	        action.sendKeys("test1").perform();
	        action.sendKeys(Keys.TAB).perform();

	        action.sendKeys("test1").perform();
	        action.sendKeys(Keys.TAB).perform();

	        action.sendKeys("test1").perform();
	        action.sendKeys(Keys.TAB).perform();

	        action.sendKeys("test1").perform();
	        action.sendKeys(Keys.TAB).perform();

	        action.sendKeys("test1").perform();
	        action.sendKeys(Keys.TAB).perform();

	        action.sendKeys("test1").perform();
	        action.sendKeys(Keys.TAB).perform();

	        action.sendKeys("test1").perform();
	        action.sendKeys(Keys.TAB).perform();

	        Thread.sleep(2000);

	        action.sendKeys(Keys.ENTER).perform();

	        Thread.sleep(5000);

	        driver.quit();
	}

}
