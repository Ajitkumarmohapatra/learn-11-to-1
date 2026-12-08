package intermediate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class options {
	 public static void main(String[] args) throws InterruptedException {

	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        driver.get("https://practice.expandtesting.com/dropdown");
	        Select s1=new Select(driver.findElement(By.xpath("//select[@id='elementsPerPageSelect']")));
	        s1.selectByValue("50");
	        String selecttext=s1.getFirstSelectedOption().getText();
	        System.out.println(selecttext);
	        driver.close();
	        
	     

}
}