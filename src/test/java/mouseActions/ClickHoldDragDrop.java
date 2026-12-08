package mouseActions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ClickHoldDragDrop {
	public static void main(String[] args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver= new ChromeDriver();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		driver.get("https://vinothqaacademy.com/mouse-event/");
		driver.manage().window().maximize();
		
		WebElement source = wait.until(ExpectedConditions.elementToBeClickable(By.id("dragItem")));
		
		WebElement target = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='dropZone']")));
		
		Actions act = new Actions(driver);

		act.clickAndHold(source).moveToElement(target).release().build().perform();
		Thread.sleep(3000);
		driver.close();
	}
}
