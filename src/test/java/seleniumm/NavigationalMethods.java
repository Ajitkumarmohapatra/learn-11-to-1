package seleniumm;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class NavigationalMethods {
	public static void main(String[]args) throws Exception {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.cleartrip.com/");
		 // Navigate
        driver.navigate().to("https://www.facebook.com");

        Thread.sleep(2000);

        // Back
        driver.navigate().back();

        Thread.sleep(2000);

        // Forward
        driver.navigate().forward();

        Thread.sleep(2000);

        // Refresh
        driver.navigate().refresh();

		
	}
}
