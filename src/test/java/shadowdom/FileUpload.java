package shadowdom;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FileUpload {
	public static void main (String []args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement ele= driver.findElement(By.id("shadow_host"));
		
		SearchContext se=ele.getShadowRoot();
		
		se.findElement(By.cssSelector("input[type='checkbox']")).click();
		
		WebElement ele2=se.findElement(By.cssSelector("input[type='file']"));
		
		
		ele2.sendKeys("C:\\Users\\AJIT KUMAR\\Downloads\\Resume_Ajit_Kumar.docx");
		System.out.println("success");
		
		Thread.sleep(3000);
		
	//	driver.close();
		
	}
}
