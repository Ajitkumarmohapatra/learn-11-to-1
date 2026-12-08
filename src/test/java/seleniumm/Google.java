package seleniumm;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Google {
	public static void main(String[] args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.google.com/");
		
		WebElement ele2 = driver.findElement(By.xpath("//textarea[@id='APjFqb']"));
		ele2.sendKeys("google adress");
		Thread.sleep(3000);

		// Capture all suggestions
		List<WebElement> suggestions = driver.findElements(By.xpath("//ul[@role='listbox']//li"));

		System.out.println("Total Suggestions: " + suggestions.size());
		for (WebElement suggestion : suggestions) {
//
			 String text1 = suggestion.getText();

			    if (text1.equalsIgnoreCase("google address change")) {
			        System.out.println("Found: " + text1);
			        break;
		    }
			System.out.println(suggestion.getText());		
		}

		driver.close();

	}
}


