package selenium_alert;



import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class EditableAlert {

    public static void main(String[] args) throws Exception {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.findElement(By.xpath("//button[text()='Prompt Alert']")).click();
        Alert art = driver.switchTo().alert();
        System.out.println(art.getText());
        
        art.sendKeys("Ajit");
       
        Thread.sleep(10000);
        art.accept();
        System.out.println("Prompt alert handled successfully");
      
//        WebElement msg = driver.findElement(By.id("demo"));
//
//        if(msg.isDisplayed())
//        {
//            System.out.println("Message is displayed");
//
//            String actualText = msg.getText();
//
//            if(actualText.equals("Hello ajit! How are you today?"))
//            {
//                System.out.println("Text Validation Passed");
//            }
//            else
//            {
//                System.out.println("Text Validation Failed");
//            }
           
     //   }
      

        driver.close();
    }
}
