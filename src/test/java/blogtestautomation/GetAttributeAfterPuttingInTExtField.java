package blogtestautomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetAttributeAfterPuttingInTExtField {
	public static void main(String[] args) {
		
		WebDriver driver= new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		WebElement name =
				driver.findElement(By.id("name"));

				name.sendKeys("28 th may");

				String value = name.getAttribute("value");

				System.out.println(value);
				
				driver.close();
	}
}
