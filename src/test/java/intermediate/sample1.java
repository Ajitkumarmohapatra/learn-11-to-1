package intermediate;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class sample1 {
	public static void main(String []args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver= new ChromeDriver();
		driver.get("");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		Actions action = new Actions(driver); // passing parameter  webdriver instance 
		
		
	}

}
