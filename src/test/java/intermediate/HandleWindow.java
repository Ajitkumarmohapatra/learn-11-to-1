package intermediate;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class HandleWindow {
	public static void main(String[]args) throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://vinothqaacademy.com/multiple-windows/");
		driver.manage().window().maximize();
		
		System.out.println(driver.getWindowHandle()); //particular window name 
		
		System.out.println(driver.getWindowHandles().size()); //1
		Thread.sleep(3000);
		driver.findElement(By.xpath("//button[text()='New Browser Tab']")).click();
		System.out.println(driver.getWindowHandles());
		
		System.out.println(driver.getWindowHandles().size());  //2
		Thread.sleep(3000);
		
		driver.switchTo().window(driver.getWindowHandles().toArray()[1].toString());
		Thread.sleep(3000);		
		driver.findElement(By.cssSelector("[type='checkbox']")).click();
		Thread.sleep(3000);
		driver.switchTo().window(driver.getWindowHandles().toArray()[0].toString());
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@class='elementor-element elementor-element-d94c712 elementor-widget elementor-widget-html']//button[@id='button1']")).click();
		Thread.sleep(2000);
		System.out.println("success");
		driver.quit();
	}

}
