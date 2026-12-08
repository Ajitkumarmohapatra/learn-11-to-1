package seleniumm;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ValidationsMethods {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        driver.get("https://parabank.parasoft.com/parabank/index.htm");

//        // Locate Elements
        WebElement loginTitle = driver.findElement(By.xpath("//h2[text()='Customer Login']"));
        WebElement username = driver.findElement(By.name("username"));
        WebElement password = driver.findElement(By.name("password"));
        WebElement loginBtn = driver.findElement(By.xpath("//input[@value='Log In']"));

      username.sendKeys("chiku");
     String str= username.getAttribute("value");
     System.out.println(str+"editbox value");
        // getText()
     
        String title = loginTitle.getText();
        System.out.println("Login Title : " + title);    
        // getAttribute()       
        System.out.println("Username Name Attribute : " + username.getAttribute("name"));
        System.out.println("Username Type Attribute : " + username.getAttribute("type"));
        System.out.println("Login Button Value : " + loginBtn.getAttribute("value"));     
        // isDisplayed()
        System.out.println("Username Displayed : " + username.isDisplayed());
        System.out.println("Password Displayed : " + password.isDisplayed());
        System.out.println("Login Button Displayed : " + loginBtn.isDisplayed());     
        // isEnabled()      
        System.out.println("Username Enabled : " + username.isEnabled());
        System.out.println("Password Enabled : " + password.isEnabled());
        System.out.println("Login Button Enabled : " + loginBtn.isEnabled()); 
      
      // driver.quit();
    }
}
