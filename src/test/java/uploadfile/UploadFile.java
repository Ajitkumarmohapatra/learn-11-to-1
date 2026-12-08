package uploadfile;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class UploadFile {
	public static void main(String[] args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver= new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement ele= driver.findElement(By.xpath("//h2[normalize-space()='Static Web Table']"));
		((org.openqa.selenium.interactions.Locatable)ele).getCoordinates().inViewPort();
		Thread.sleep(3000);
		WebElement upload = driver.findElement(By.cssSelector("input[type='file']"));

		upload.sendKeys("C:\\Users\\AJIT KUMAR\\Downloads\\june21.docx");
		
		driver.findElement(By.xpath("//button[text()='Upload Single File']")).click();

		System.out.println("File Uploaded Successfully");
		
	//	 driver.close();
	}

}
