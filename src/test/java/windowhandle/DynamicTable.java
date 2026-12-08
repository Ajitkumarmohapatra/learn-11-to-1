package windowhandle;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicTable {

	public static void main(String[] args) throws Exception {

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://testautomationpractice.blogspot.com/");

		// Scroll to Dynamic Web Table
		WebElement dynamicTable = driver.findElement(By.xpath("//h2[text()='Dynamic Web Table']"));

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", dynamicTable);

		Thread.sleep(2000);

		// Get all rows
		List<WebElement> rows = driver.findElements(By.xpath("//table[@id='taskTable']//tbody/tr"));

		System.out.println("Total Rows = " + rows.size());

		// Print complete table
		for (WebElement row : rows) {

			List<WebElement> cols = row.findElements(By.tagName("td"));

			for (WebElement col : cols) {
				System.out.print(col.getText() + "\t");
			}

			System.out.println();
		}

		

		// Find Chrome row and print details
		for (WebElement row : rows) {

			List<WebElement> cols = row.findElements(By.tagName("td"));

			String processName = cols.get(0).getText();

			if (processName.equalsIgnoreCase("Chrome")) {

				System.out.println("Chrome Details");
				System.out.println("Name    : " + cols.get(0).getText());
				System.out.println("Disk    : " + cols.get(1).getText());
				System.out.println("CPU     : " + cols.get(2).getText());
				System.out.println("Network : " + cols.get(3).getText());
				System.out.println("Memory  : " + cols.get(4).getText());

				break;
			}
		}

		// Find Firefox Memory
		for (WebElement row : rows) {

			List<WebElement> cols = row.findElements(By.tagName("td"));

			String processName = cols.get(0).getText();

			if (processName.equalsIgnoreCase("Firefox")) {

				System.out.println("Firefox Memory = "
						+ cols.get(4).getText());

				break;
			}
		}

	//	driver.quit();
	}
}