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

public class Screenshot {
//	public WebDriver driver;
//
//	@Test
//	public void test() throws Exception  {
//		String path ="D:\\ClasssRoom-Testing\\batch11to1\\target\\newImg.png";
//		WebDriverManager.chromedriver().setup();
//		 driver = new ChromeDriver();
//		driver.get("https://www.google.co.in/");
//		driver.manage().window().maximize();
//		File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
//		FileUtils.copyFile(src, new File(path));
//		System.out.println("success");
//		driver.quit();
//		
//	}
	public static void main(String[] args) throws Exception {
		String path1 ="D:\\ClasssRoom-Testing\\batch11to1\\target\\newss.png";
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://mifos.org/mifos-x/demo/");
		Thread.sleep(3000);
		File src= ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src, new File(path1));
		System.out.println("success");
		driver.close();
	}

}
