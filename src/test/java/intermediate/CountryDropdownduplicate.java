package intermediate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class CountryDropdownduplicate {
	public static void main(String[]args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver= new ChromeDriver();
		driver.get("https://practice.expandtesting.com/dropdown");
		driver.manage().window().maximize();
		Select s= new Select(driver.findElement(By.xpath("//select[@id='country']")));
		 s.selectByVisibleText("Afghanistan");
		 
		 // print value on console 
		String selectCountry=s.getFirstSelectedOption().getText();
		System.out.println(selectCountry);
		driver.close();
		}

}
