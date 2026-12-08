package intermediate;

import java.io.File;
import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.support.ui.*;

public class DownloadFil {

    public static void main(String[] args) throws Exception {

        String downloadPath = "C:\\Users\\AJIT KUMAR\\Downloads";

        ChromeOptions options = new ChromeOptions();
        
        options.addArguments("start-maximized");
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-infobars");
        options.addArguments("--disable-extensions");
        options.addArguments("--disable-popup-blocking"); 
        
        
        //configure chrome browser download settings
        HashMap<String, Object> obj = new HashMap<>();
        obj.put("download.default_directory", downloadPath);
        obj.put("download.prompt_for_download", false);
       obj.put("download.directory_upgrade", true);
        obj.put("safebrowsing.enabled", true);
        obj.put("profile.default_content_settings.popups", 0);        // block all
   
        //apply all hmap settings to chrome before launch
        options.setExperimentalOption("prefs", obj);

        WebDriver driver = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        driver.get("https://practice.expandtesting.com/download");

       
        WebElement fileLink = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='cdct.jpg']") ));
      
        ((org.openqa.selenium.interactions.Locatable) fileLink).getCoordinates().inViewPort();


        wait.until(ExpectedConditions.elementToBeClickable(fileLink)).click();

        //  Verify download
        boolean isDownloaded = waitForDownload(downloadPath, "cdct.jpg");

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
//                	String name = file.getName();
//                	System.out.println(name);
                    if (file.getName().equals(fileName)
                            && !file.getName().endsWith(".crdownload")) {
                    	//chrome download check
                        return true;
                    }
                }
            }

            Thread.sleep(3000);
        }
        return false;
    }
}