package intermediate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;

public class SingleBrokenImage {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.tutorialspoint.com/selenium/practice/broken-links.php");

        // Locate ONLY the broken image (using heading reference)
        WebElement brokenImage = driver.findElement(
                By.xpath("//h3[text()='Broken image']/following-sibling::img"));

        // Get image source
        String src = brokenImage.getAttribute("src");

        // Use JavaScript to check
        JavascriptExecutor js = (JavascriptExecutor) driver;

        Boolean isLoaded = (Boolean) js.executeScript(
                "return arguments[0].complete && arguments[0].naturalWidth > 0", brokenImage);

        if (isLoaded) {
            System.out.println("Image is VALID → " + src);
        } else {
            System.out.println("Image is BROKEN → " + src);
        }

        driver.quit();
    }
}
