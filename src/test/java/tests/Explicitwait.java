package tests;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Explicitwait {
	public static void main(String[]args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver= new ChromeDriver();
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
		driver.get("https://parabank.parasoft.com/parabank/index.htm?ConnType=JDBC");
		WebElement usrid=driver.findElement(By.xpath("//input[@name='username']"));
		usrid.sendKeys("test1");
		WebElement pswrd=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='password']")));
		pswrd.sendKeys("test1");
		WebElement login=driver.findElement(By.xpath("//input[@value='Log In']"));
		login.submit();
		Thread.sleep(3000);
		driver.navigate().refresh();
		Alert alrt= driver.switchTo().alert();
		alrt.accept();
		WebElement logout= driver.findElement(By.xpath("//a[normalize-space()='Log Out']"));
		logout.click();
		System.out.println("successfully logged out ..");
		
		
		}

}
