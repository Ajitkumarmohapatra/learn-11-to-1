package intermediate;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class chkDownload {

    public static void main(String[] args) throws Exception {

        String downloadPath = "C:\\Users\\AJIT KUMAR\\Downloads";

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("download.default_directory", downloadPath);
        prefs.put("download.prompt_for_download", false);

        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("prefs", prefs);

        WebDriver driver = new ChromeDriver(options);

        driver.get("https://practice.expandtesting.com/download");
        driver.manage().window().maximize();

        // Click download link
     //   driver.findElement(By.partialLinkText("1776083920194_sreenshot1.png")).click();
       WebElement el= driver.findElement(By.linkText("           1776087356879_DNDAgentFile.txt         "));
        Thread.sleep(3000);
        
        System.out.println("download");

        // Verify download
        File file = new File(downloadPath + "\\1776083920194_screenshot1.png");

        if(file.exists()) {
            System.out.println("Download successful");
        } else {
            System.out.println("Download failed");
        }

        driver.quit();
    }
}
