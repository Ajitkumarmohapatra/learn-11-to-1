package seleniumm;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class GetText_GetAttribute {
	public static void main(String[] args) throws Exception {
		WebDriverManager.chromedriver().setup();

		WebDriver driver = new ChromeDriver();

		driver.get("https://www.google.com");

		WebElement ele = driver.findElement(By.linkText("About"));
		System.out.println(ele.getText());

		WebElement search = driver.findElement(By.id("APjFqb"));

		search.sendKeys("google address with dt");

		// Get value BEFORE submit
		System.out.println(search.getAttribute("value"));

		search.submit();
		driver.close();
	}

}
