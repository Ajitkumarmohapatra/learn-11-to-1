package mouseActions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Exx {
	public static void main(String []args) throws Exception {
		WebDriverManager.chromedriver().setup();
		
		WebDriver driver= new ChromeDriver();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		driver.manage().window().maximize();
		driver.get("https://vinothqaacademy.com/mouse-event");
		WebElement ele = wait.until(ExpectedConditions.elementToBeClickable(By.id("dragItem")));
		
		Thread.sleep(3000);
		driver.close();
	}

}
