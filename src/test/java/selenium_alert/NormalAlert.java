package selenium_alert;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NormalAlert {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");       
        driver.manage().window().maximize();
        driver.findElement(By.xpath("//button[text()='Simple Alert']")).click();
        Alert alert = driver.switchTo().alert();
        System.out.println(alert.getText());
        alert.accept();

        
        driver.findElement(By.id("confirmBtn")).click();
        Alert art= driver.switchTo().alert();
        System.out.println(alert.getText());
        System.out.println(art.getText());
        art.accept();
    //    driver.quit();
    }
}
