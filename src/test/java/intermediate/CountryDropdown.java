package intermediate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class CountryDropdown {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://practice.expandtesting.com/dropdown");
     
        WebElement countryLabel = driver.findElement(By.xpath("//h2[normalize-space()='Country selection']"));
        System.out.println("Label Text: " + countryLabel.getText());
       
        WebElement countryDropdown = driver.findElement(By.xpath("//select[@id='country']"));
        Select select = new Select(countryDropdown);
        Thread.sleep(3000);
        // Select country (example)
        select.selectByVisibleText("India");
        // Print selected value
        String selectedCountry = select.getFirstSelectedOption().getText();
        System.out.println("Selected Country: " + selectedCountry);

        driver.quit();
    }
}
