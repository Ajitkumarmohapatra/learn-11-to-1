package windowhandle;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PaginationTable {

	public static void main(String[] args) throws Exception  {

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://testautomationpractice.blogspot.com/");

		// Scroll to Pagination Table
		WebElement table = driver.findElement(By.xpath("//h2[normalize-space()='Pagination Web Table']"));

		 ((org.openqa.selenium.interactions.Locatable)table).getCoordinates().inViewPort();

		Thread.sleep(2000);

		// Get total pages
		List<WebElement> pages = driver.findElements(By.xpath("//ul[@id='pagination']/li/a"));

		int totalPages = pages.size();

		System.out.println("Total Pages = " + totalPages);

		

		// Visit all pages
		for (int p = 1; p <= totalPages; p++) {

			driver.findElement(By.xpath("//ul[@id='pagination']/li[" + p + "]/a")).click();

			Thread.sleep(1000);

			System.out.println("Current Page = " + p);

			List<WebElement> rows = driver.findElements(By.xpath("//table[@id='productTable']//tbody/tr"));  //Get All Rows on the Current Page

			for (WebElement row : rows) {

				String productName = row.findElement(By.xpath("./td[2]")).getText();   //For each row, it extracts the text from the 2nd column (td[2])

				System.out.println(productName);

				// Select checkbox
				WebElement checkbox = row.findElement(By.xpath("./td[4]/input"));

				if (!checkbox.isSelected()) {
					checkbox.click();
				}
			}

			
		}
		
		System.out.println(" SEARCH PRODUCT ");

		String searchProduct = "Soundbar";
		boolean found = false;

		for (int p = 1; p <= totalPages; p++) {

			driver.findElement(By.xpath("//ul[@id='pagination']/li[" + p + "]/a")).click();

			Thread.sleep(1000);

			List<WebElement> rows = driver.findElements(By.xpath("//table[@id='productTable']//tbody/tr"));

			for (WebElement row : rows) {

				String productName = row.findElement(By.xpath("./td[2]")).getText();

				if (productName.equalsIgnoreCase(searchProduct)) {

					System.out.println(searchProduct + " found on page " + p);

					row.findElement(By.xpath("./td[4]/input")).click();

					found = true;
					break;
				}
			}

			if (found) {
				break;
			}
		}

		if (!found) {
			System.out.println(searchProduct + " not found");
		}

		driver.quit();
	}
}
