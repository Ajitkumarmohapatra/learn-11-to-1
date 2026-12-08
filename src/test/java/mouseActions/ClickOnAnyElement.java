package mouseActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ClickOnAnyElement {

	public static void main(String[] args) throws Exception {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("https://vinothqaacademy.com/mouse-event/");

		WebElement doubleClick = driver.findElement(By.xpath("//button[text()='Double Click Me']"));

		Thread.sleep(3000);
		Actions act = new Actions(driver);
		// Double Click
		act.doubleClick(doubleClick).perform();
		// Capture Status
		WebElement status1 = driver.findElement(By.xpath("//span[@id='doubleStatus']"));

		String actsts = status1.getText();
		System.out.println("Status : " + actsts);
		// Validation
		if (actsts.contains("Double Click Detected")) {
			System.out.println(" Double Click Successful");
		} else {
			System.out.println(" Double Click Failed");
		}

//		// Right Click
//		WebElement rightClickBtn = driver.findElement(By.xpath("//button[text()='Right Click Me']"));
//
//		// Perform Right Click
//
//		act.contextClick(rightClickBtn).perform();
//
//		// Capture Status
//		WebElement status = driver.findElement(By.xpath("//span[@id='rightStatus']"));
//
//		String actualStatus = status.getText();
//
//		System.out.println("Status  " + actualStatus);
//
//		// Validation
//		if (actualStatus.contains("Menu opened")) {
//			System.out.println("Double Click Successful");
//		} else {
//			System.out.println("Double Click Failed");
//		}

		driver.quit();
	}
}