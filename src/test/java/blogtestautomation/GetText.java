package blogtestautomation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class GetText {
	public static void main(String[]args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver= new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		WebElement ele=driver.findElement(By.xpath("//span[text()=\"For Selenium, Cypress & Playwright\"]"));
		String text2=ele.getText();
		System.out.println(text2);
		
		
		WebElement ele2=driver.findElement(By.xpath("//h1[contains(text(),'Automation Testing Practice')]"));
		String text=ele2.getText();
		System.out.println(text);
		
		WebElement ele3=driver.findElement(By.linkText("Home"));
		String text3=ele3.getText();
		System.out.println(text3);
		
		
		 List<WebElement> menu =
			        driver.findElements(By.xpath("//div[@class='widget-content']//a"));

			        for(WebElement ele00 : menu)
			        {
			            System.out.println(ele00.getText());
			        }
		
		driver.close();
		
	}

}
