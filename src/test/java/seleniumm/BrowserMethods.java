package seleniumm;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BrowserMethods {
	public static void main(String[]args) {
		WebDriverManager.chromedriver().setup();
		  WebDriver driver = new ChromeDriver();

	       
	        driver.get("https://testautomationpractice.blogspot.com/");
	        driver.manage().window().maximize();
	WebElement ele=driver.findElement(By.xpath("//input[@id='sunday']"));
	System.out.println(ele.isSelected());
	//WebElement ele2=driver.findElement(By.xpath("//textarea[@id='APjFqb']"));
	//System.out.println(ele2.isEnabled());
	        driver.quit();
	}
}
