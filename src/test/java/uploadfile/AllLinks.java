package uploadfile;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AllLinks {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");

        List<WebElement> links = driver.findElements(By.tagName("a"));

        System.out.println("Total links are " + links.size());

        for (WebElement link : links) {

            String linkText = link.getText();
            String url = link.getAttribute("href");

            if (url == null || url.isEmpty()) {
                continue;
            }
            try {
            	URL urlobj = new URL(url);
            	URLConnection connection = urlobj.openConnection();
            	HttpURLConnection obj = (HttpURLConnection) connection;  // downcasting 

                obj.setConnectTimeout(5000);
                obj.setReadTimeout(5000);

                obj.connect();
                int responseCode = obj.getResponseCode();
                if (responseCode >= 400) {
                    System.out.println(linkText +" Broken Link " + responseCode);
                } else {
                    System.out.println(linkText +" Valid Link " + responseCode);
                }
                obj.disconnect();
            } catch (Exception e) {
                System.out.println(linkText +" Error checking link"+e.getMessage());
            }
        }

        driver.quit();
    }
}