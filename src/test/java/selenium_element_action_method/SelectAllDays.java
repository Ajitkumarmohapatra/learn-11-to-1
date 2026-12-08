package selenium_element_action_method;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SelectAllDays {

    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.get("https://testautomationpractice.blogspot.com/");

        List<WebElement> days = driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));

        for (WebElement day : days) {

            day.click(); 

            if (day.isSelected()) {
                System.out.println(day.getAttribute("value"));
            }
        }

     //   driver.quit();
    }
}
