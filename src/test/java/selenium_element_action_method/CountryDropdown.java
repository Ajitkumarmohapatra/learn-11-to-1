package selenium_element_action_method;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class CountryDropdown {
	public static void main(String[] args) {
				
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds((15)));

        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
        
        Select country = new Select(driver.findElement(By.xpath("//select[@id='country']")));
         country.selectByVisibleText("India");
        System.out.println("country selected .");
        
        System.out.println(country.getFirstSelectedOption());
       //Returns the first selected option in a dropdown.
  
               
    //    driver.findElement(By.xpath("//option[@value='white']")).click();
      //  System.out.println("pass");
	}

}
