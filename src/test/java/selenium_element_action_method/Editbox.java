package selenium_element_action_method;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Editbox {
	
	public static void main(String[] args) {
		 WebDriver driver = new ChromeDriver();

	        driver.get("https://testautomationpractice.blogspot.com/");

	        driver.findElement(By.id("textarea"))
	              .sendKeys("Learning Selenium Automation");
	        
	        driver.findElement(By.xpath("//button[text()='START']")).click();
	        System.out.println("successfully clicked .");

	        WebElement ele= driver.findElement(By.id("male"));
	        ele.click();

      System.out.println(driver.findElement(By.id("male")).isSelected()); // true
//      WebElement b=driver.findElement(By.id("male"));
//      b.isSelected();
//      System.out.println(b);
//      
      System.out.println("success");
      if(ele.isSelected()) {
    	  System.out.println("male radio button clicked .............");
      }else {
    	  System.out.println("male radio button is not selected ....");
      }
      
      driver.findElement(By.linkText("GUI Elements")).click();
      System.out.println("element clicked ...");
      
      
      WebElement logo = driver.findElement(By.xpath("//img"));

      System.out.println( "Logo Displayed : " + logo.isDisplayed());
      
      
      WebElement image = driver.findElement(By.xpath("//img"));

      System.out.println(image.isDisplayed());
        
      Select colors =new Select(driver.findElement(By.id("colors")));

      colors.selectByVisibleText("Red");

      colors.selectByVisibleText("Blue");

      System.out.println(colors.isMultiple());

      
	     //   driver.quit();
	}

}
