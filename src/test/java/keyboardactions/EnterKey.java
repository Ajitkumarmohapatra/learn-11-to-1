package keyboardactions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class EnterKey {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.google.com");
        
        Actions action = new Actions(driver);       
        
        WebElement ele=  driver.findElement(By.name("q"));
        
        ele.sendKeys("todays weather ");
        
        ele.sendKeys(Keys.ENTER);
        Thread.sleep(3000);
        System.out.println("Sucessfully performed mouse actions");
    }
}

