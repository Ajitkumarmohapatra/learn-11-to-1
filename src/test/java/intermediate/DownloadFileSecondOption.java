package intermediate;

import java.io.File;
import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DownloadFileSecondOption {
	public static void main(String[] args) throws Exception {

        String downloadPath = "C:\\Users\\AJIT KUMAR\\Downloads";

        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized");

        HashMap<String, Object> prefs = new HashMap<>();
        prefs.put("download.default_directory", downloadPath);
        prefs.put("download.prompt_for_download", false);
        prefs.put("download.directory_upgrade", true);
        prefs.put("safebrowsing.enabled", true);
        
     //  MOST IMPORTANT (fix for Save As popup)
        prefs.put("profile.default_content_settings.popups", 0);        
        options.setExperimentalOption("prefs", prefs);
     // Optional stability
     options.addArguments("--disable-notifications");
     options.addArguments("--disable-infobars");
     options.addArguments("--disable-extensions");

        options.setExperimentalOption("prefs", prefs);

        WebDriver driver = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        driver.get("https://practice.expandtesting.com/download");
        //  WAIT for page load properly
        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//a[contains(@href,'test-upload')] [1]")
        ));

        //  Correct locator (MOST STABLE)
        WebElement fileLink = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//a[contains(@href,'test-upload')] [1]")
                )
        );
        //  Scroll + JS click
        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);", fileLink);

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", fileLink);

        //  Verify download
        boolean isDownloaded = waitForDownload(downloadPath, "DNDAgentFile");

        if (isDownloaded) {
            System.out.println(" File downloaded successfully");
        } else {
            System.out.println(" Download failed");
        }

        driver.quit();
    }

    public static boolean waitForDownload(String path, String fileName) throws InterruptedException {
        File dir = new File(path);

        for (int i = 0; i < 20; i++) {

            File[] files = dir.listFiles();

            if (files != null) {
                for (File file : files) {
                    if (file.getName().contains(fileName) &&
                        !file.getName().endsWith(".crdownload")) {
                        return true;
                    }
                }
            }

            Thread.sleep(1000);
        }
        return false;

}
}