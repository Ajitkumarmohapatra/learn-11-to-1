package windowhandle;


import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Table {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://testautomationpractice.blogspot.com/");

		// Scroll to Static Web Table
		WebElement table = driver.findElement(By.xpath("//h2[text()='Static Web Table']"));

		((org.openqa.selenium.JavascriptExecutor) driver)
				.executeScript("arguments[0].scrollIntoView();", table);

		// Count Rows
		int rows = driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();

		System.out.println("Total Rows = " + rows);

		// Count Columns
		int colum = driver.findElements(By.xpath("//table[@name='BookTable']//th")).size();

		System.out.println("Total Columns  is" + colum);

		

		// Print Complete Table Data
		for (int r = 1; r <= rows; r++) {

			for (int c = 1; c <= colum; c++) {

				String data = driver.findElement(
						By.xpath("//table[@name='BookTable']//tr[" + r + "]/*[" + c + "]"))
						.getText();

				System.out.print(data + "\t");
			}

			System.out.println();
		}

		
		// Print Books Written By Mukesh
		System.out.println("Books Written By Mukesh:");

		for (int r = 2; r <= rows; r++) {

			String author = driver.findElement(
					By.xpath("//table[@name='BookTable']//tr[" + r + "]/td[2]"))
					.getText();

			if (author.equals("Mukesh")) {

				String book = driver.findElement(
						By.xpath("//table[@name='BookTable']//tr[" + r + "]/td[1]"))
						.getText();

				System.out.println(book);
			}
		}

		

		// Get Price Of Master In Selenium

		String price = driver.findElement(
				By.xpath("//td[text()='Master In Selenium']/following-sibling::td[2]"))
				.getText();

		System.out.println("Price Of Master In Selenium = " + price);

		

		// Calculate Total Price

		int totalPrice = 0;

		for (int r = 2; r <= rows; r++) {

			String p = driver.findElement(
					By.xpath("//table[@name='BookTable']//tr[" + r + "]/td[4]"))
					.getText();

			totalPrice = totalPrice + Integer.parseInt(p);
		}

		System.out.println("Total Price = " + totalPrice);

		driver.quit();
	}
}
