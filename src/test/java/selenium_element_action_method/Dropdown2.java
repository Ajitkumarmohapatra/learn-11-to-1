package selenium_element_action_method;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Dropdown2 {
	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();

        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
        
        Select country =
                new Select(driver.findElement(By.xpath("//select[@id='country']")));
        
      //  country.selectByIndex(2);
      //  country.selectByContainsVisibleText("Canada");
        country.selectByVisibleText("France");
        System.out.println(country.getFirstSelectedOption().getText());
        
        
        // Locate Country Dropdown
        WebElement countryDropdown = driver.findElement(By.id("country"));

        // Create Select object
        Select select = new Select(countryDropdown);

        // Get all options
        List<WebElement> allOptions = select.getOptions();

        System.out.println("Total Options: " + allOptions.size());

        // Print all dropdown values
        for (WebElement option : allOptions) {
            System.out.println(option.getText());
        }
        System.out.println("passed");
        
        
        Select s= new Select(driver.findElement(By.id("colors")));
        List<WebElement> allColors=s.getOptions();
        System.out.println("all colore :"+allColors.size());
        for(WebElement op:allColors) {
        		System.out.println(op.getText());
        }
        System.out.println("all colors printed .");
        
          driver.close();
	

        
        }
     

}