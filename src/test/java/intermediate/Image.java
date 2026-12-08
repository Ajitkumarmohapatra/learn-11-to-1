package intermediate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.JavascriptExecutor;

public class Image {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.tutorialspoint.com/selenium/practice/broken-links.php");

        // Locate image
        WebElement image = driver.findElement(By.xpath("//img"));

        // 1️⃣ Check if displayed
        if(image.isDisplayed()) {
            System.out.println("Image is displayed");
        } else {
            System.out.println("Image is not displayed");
        }

        // 2️⃣ Check if image is broken or not
        JavascriptExecutor js = (JavascriptExecutor) driver;

        Boolean isImageLoaded = (Boolean) js.executeScript(
                "return arguments[0].complete && arguments[0].naturalWidth > 0", image);

        if(isImageLoaded) {
            System.out.println("Image is VALID (Not Broken)");
        } else {
            System.out.println("Image is BROKEN");
        }

        driver.quit();
    }
}
