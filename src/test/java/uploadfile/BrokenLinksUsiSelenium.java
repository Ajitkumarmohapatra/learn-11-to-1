package uploadfile;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLinksUsiSelenium {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://testautomationpractice.blogspot.com/");

        // Locate all links under Broken Links section
        List<WebElement> links = driver.findElements(By.xpath("//div[@id='broken-links']//a"));

        System.out.println("Total Links: " + links.size());

        for (WebElement link : links) {

            String url = link.getAttribute("href");
            String linkText = link.getText();

            try {

                URL u = new URL(url); // used to open the connection 
                // converts string url into a java url 
                HttpURLConnection conn =(HttpURLConnection) u.openConnection(); //opens a connection to the resource at that URL
                
                //used to send HTTP requests and read responses
                
                conn.connect();

                int responseCode = conn.getResponseCode();

                if (responseCode >= 400) {

                    System.out.println(linkText +" --> Broken Link --> " + responseCode);

                } else {

                    System.out.println(linkText +" --> Valid Link --> " + responseCode);
                }

                conn.disconnect();

            } catch (Exception e) {

                System.out.println(linkText +" --> Exception Occurred");
            }
        }

        driver.quit();
    }
}
