package keyboardactions;
	import org.openqa.selenium.By;
	import org.openqa.selenium.Keys;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.interactions.Actions;

	public class PutSelectAllCopyClearThenPaste {
	    public static void main(String[] args) throws InterruptedException {
	        
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://testautomationpractice.blogspot.com/");
	        Thread.sleep(2000);
	           
	        WebElement nameField = driver.findElement(By.id("name"));
	        nameField.click();
	        Thread.sleep(3000);
	        System.out.println("Clicked Name Field");
	        
	       
	        nameField.sendKeys("Hello Selenium");
	        Thread.sleep(2000);    
	        Actions actions = new Actions(driver);
	        actions.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform();
	        Thread.sleep(2000);
	        System.out.println("Selected All Text");
	        
	       
	        actions.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).perform();
	        Thread.sleep(2000);
	        System.out.println("Copied Text");
	        nameField.clear();
	        Thread.sleep(2000);
	        System.out.println(" Cleared Name Field");
	        // Click field again after clear
	        nameField.click();
	        Thread.sleep(1000);	        
	        // Paste (Ctrl + V)
	        actions.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();
	        Thread.sleep(2000);
	        System.out.println("Pasted Text Back");
	       	        
	        String value = nameField.getAttribute("value");
	        System.out.println("Final Value " + value); 
	       
	      //  driver.quit();
	    }
	}
