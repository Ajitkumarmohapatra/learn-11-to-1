package seleniumm;



import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Screenshot1 {
	
	public static void main(String[]args) throws Exception { 
	
		WebDriverManager.chromedriver().setup();
		WebDriver driver= new ChromeDriver();

		String path ="D:\\ClasssRoom-Testing\\batch11to1\\target\\chik.png";
		 
		driver.get("https://www.google.co.in/");
		driver.manage().window().maximize();
		File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src, new File(path));
		System.out.println("success");
		driver.quit();
		
	}

}
