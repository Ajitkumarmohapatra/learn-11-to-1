package tests;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GiveSuggestion {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.google.com");
        driver.findElement(By.name("q")).sendKeys("java");  
        Thread.sleep(2000);
        List<WebElement> ele = driver.findElements(By.xpath("//ul[@role='listbox']//li//span")); 
        System.out.println("Total suggestions: " + ele.size());

        for (WebElement suggestion : ele) {
            System.out.println(suggestion.getText());
        }

        driver.quit();
    }
} 