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

public class DownlodF123 {

    public static void main(String[] args) throws Exception {

        String downloadPath = "C:\\Users\\AJIT KUMAR\\Downloads";
        String fileName = "cdct.jpg";

//        // Delete old file if it already exists
//        File oldFile = new File(downloadPath + "\\" + fileName);
//        if (oldFile.exists()) {
//            oldFile.delete();
//        }

        ChromeOptions options = new ChromeOptions();

        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--disable-extensions");

        // Download preferences
        HashMap<String, Object> prefs = new HashMap<>();
        prefs.put("download.default_directory", downloadPath);
        prefs.put("download.prompt_for_download", false);
        prefs.put("download.directory_upgrade", true);
        prefs.put("safebrowsing.enabled", true);

        options.setExperimentalOption("prefs", prefs);

        WebDriver driver = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        driver.get("https://practice.expandtesting.com/download");

        WebElement fileLink = wait.until(ExpectedConditions.visibilityOfElementLocated( By.xpath("//a[normalize-space()='cdct.jpg']")));

        // Scroll into view
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block:'center'});", fileLink);

        Thread.sleep(1000);

        // Click using JavaScript
        js.executeScript("arguments[0].click();", fileLink);

        // Verify download
        boolean isDownloaded = waitForDownload(downloadPath, fileName);

        if (isDownloaded) {
            System.out.println("File downloaded successfully");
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

                    System.out.println(file.getName());

                    if (file.getName().equals(fileName)
                            && file.length() > 0 && !file.getName().endsWith(".crdownload")) {

                        return true;
                    }
                }
            }

            Thread.sleep(1000);
        }

        return false;
    }
}