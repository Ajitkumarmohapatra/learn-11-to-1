package uploadfile;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Iframe {
	public static void main(String[] args) throws Exception {
		
		        WebDriver driver = new ChromeDriver();

		        driver.get("https://demo.automationtesting.in/Frames.html");
		        driver.manage().window().maximize();
		        
		        WebElement otFrame = driver.findElement(By.id("singleframe"));
		        driver.switchTo().frame(otFrame);
		        
		        driver.findElement(By.xpath("//input[@type='text']")).sendKeys("outerframe..");
		        Thread.sleep(4000);
		        driver.switchTo().parentFrame();

		        driver.findElement(By.xpath("//a[normalize-space()='Iframe with in an Iframe']")).click();
		       
		        driver.switchTo().frame(otFrame);

		        // Switch to inner frame
		        WebElement inrFrame = driver.findElement(By.xpath("//iframe[@src='SingleFrame.html' and @style='float: left;height: 250px;width: 400px']"));
		        driver.switchTo().frame(inrFrame);
		        driver.findElement(By.xpath("//input[@type='text']")).sendKeys("inner iframe ");

		        Thread.sleep(3000);

		        driver.quit();
		    }
		
	}

