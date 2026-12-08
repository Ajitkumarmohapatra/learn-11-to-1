package selenium_element_action_method;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DatePicker3 {

    public static void main(String[] args) throws Exception {

        WebDriverManager.chromedriver().setup();

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
        
        driver.findElement(By.id("start-date")) .click();

		
		  driver.findElement(By.id("start-date")).sendKeys("13-05-2023");
		 
		  driver.findElement(By.id("end-date")).sendKeys("28-07-2027");
		  
		 driver.findElement(By.xpath("//button[text()='Submit']")) .click();
		  
		  System.out.println("Date range selected successfully");
		  Thread.sleep(3000);		 
     //   driver.quit();
		  
				
    }
}
