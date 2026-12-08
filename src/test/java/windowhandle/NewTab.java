package windowhandle;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NewTab {
	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://testautomationpractice.blogspot.com/");

		String parentWindow = driver.getWindowHandle();
        System.out.println(parentWindow);
        System.out.println(driver.getWindowHandles().size());

        driver.findElement(By.xpath("//button[text()='New Tab']")).click();
        Thread.sleep(3000);
        System.out.println(driver.getWindowHandles());
        System.out.println(driver.getWindowHandles().size());
        driver.switchTo().window(driver.getWindowHandles().toArray()[1].toString());
   
        
        WebElement ele1=driver.findElement(By.xpath("//div[@id='Attribution1']//div[@class='widget-content']"));
        ((org.openqa.selenium.interactions.Locatable)ele1).getCoordinates().inViewPort();
        
        System.out.println("success1");
        Thread.sleep(3000);
    //    driver.manage().window().minimize();
        Thread.sleep(3000);
        driver.switchTo().window(driver.getWindowHandles().toArray()[0].toString());
        Thread.sleep(3000);
        
        driver.findElement(By.id("phone")).sendKeys("9853978470");
        System.out.println("success2");

		System.out.println("Back to Home Tab Successfully");
		
		driver.quit();
	}
}
