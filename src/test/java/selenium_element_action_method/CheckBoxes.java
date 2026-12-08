package selenium_element_action_method;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CheckBoxes {
	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver= new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();		
		// driver.findElement(By.id("monday")).click();
	  //    driver.findElement(By.id("friday")).click();      
	      String[] days = {"monday", "friday","sunday"};

	      for(String day : days) {
	          WebElement checkbox = driver.findElement(By.id(day));
	          checkbox.click();

	          if(checkbox.isSelected()) {
	              System.out.println(day);
	          }
	      }
	      System.out.println("passed");
	      
	      
	    // driver.close();
	}

}
