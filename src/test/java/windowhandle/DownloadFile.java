package windowhandle;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DownloadFile {

	public static void main(String[] args) throws Exception {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://testautomationpractice.blogspot.com/");

		// Scroll to Download Files link

		WebElement link = driver.findElement(By.linkText("Download Files"));

		((org.openqa.selenium.interactions.Locatable) link).getCoordinates().inViewPort();

		Thread.sleep(2000);

		link.click();

		Thread.sleep(3000);

		
		// Generate and Download Text File
	

		driver.findElement(By.id("inputText")).sendKeys("Hello Ajit");

		driver.findElement(By.xpath("//button[@id='generateTxt']")).click();

		Thread.sleep(2000);

		driver.findElement(By.xpath("//a[@id='txtDownloadLink']")).click();

		Thread.sleep(5000);

		
		// Generate and Download PDF File
		

		driver.findElement(By.id("inputText")).clear();

		driver.findElement(By.id("inputText")).sendKeys("PDF Download file");

		driver.findElement(By.xpath("//button[@id='generatePdf']"))
				.click();

		Thread.sleep(2000);

		driver.findElement(By.xpath("//a[@id='pdfDownloadLink']")).click();

		Thread.sleep(5000);

		
		// Download Existing PDF Download
		

		driver.findElement(By.xpath("//button[normalize-space()='Download PDF File']")).click();
//(//button[contains(text(),'Download PDF File')])[2]
		Thread.sleep(5000);

		
		// Print Downloads Folder Files
		

		String downloadPath = "C:\\Users\\AJIT KUMAR\\Downloads";

		File txtFile = new File(downloadPath + "\\info.txt");
		File pdfFile = new File(downloadPath + "\\info.pdf");

		

		if (txtFile.exists()) {
			System.out.println("info.txt Downloaded Successfully");
			System.out.println("Path : " + txtFile.getAbsolutePath());
		} else {
			System.out.println("info.txt NOT Downloaded");
		}

		if (pdfFile.exists()) {
			System.out.println("info.pdf Downloaded Successfully");
			System.out.println("Path : " + pdfFile.getAbsolutePath());
		} else {
			System.out.println("info.pdf NOT Downloaded");
		}


		 driver.quit();
	}
}



























//boolean txtFound = false;
//boolean pdfFound = false;
//
//for (File f : files) {
//
//    String fileName = f.getName();
//
//    if (fileName.equalsIgnoreCase("info.txt")) {
//        txtFound = true;
//        System.out.println("Found : " + fileName);
//    }
//
//    if (fileName.equalsIgnoreCase("info.pdf")) {
//        pdfFound = true;
//        System.out.println("Found : " + fileName);
//    }
//}
//
//if (txtFound) {
//    System.out.println("info.txt Downloaded Successfully");
//} else {
//    System.out.println("info.txt NOT Downloaded");
//}
//
//if (pdfFound) {
//    System.out.println("info.pdf Downloaded Successfully");
//} else {
//    System.out.println("info.pdf NOT Downloaded");
//}