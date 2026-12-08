package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class example {
	
	@Test
	public void run() throws Exception {
		WebDriverManager.chromedriver().setup();
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=10796302166761169006&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9062257&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		 WebElement loginTitle = driver.findElement(By.xpath("//a[@id='nav-logo-sprites']"));
		 WebElement searchbox=driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
		 WebElement enter=driver.findElement(By.xpath("//input[@id='nav-search-submit-button']"));
		 
		 String titleText = loginTitle.getText();
	        System.out.println("Login Title Text: " + titleText);
	        
	        String buttonValue = enter.getAttribute("value");
	        System.out.println("Login Button Value: " + buttonValue);
	        
	        boolean isUserDisplayed = searchbox.isDisplayed();
	        System.out.println("Username displayed: " + isUserDisplayed);
	        
	        String buttonValue1 = enter.getAttribute("value");
	        System.out.println("Login Button Value: " + buttonValue1);
	        
	        boolean isloginTitleDisplayed = loginTitle.isDisplayed();
	        System.out.println("Username displayed: " + isloginTitleDisplayed);
	}

}
