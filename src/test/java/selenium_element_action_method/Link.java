package selenium_element_action_method;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Link {

    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://testautomationpractice.blogspot.com/");

        // Locate the link
        WebElement link = driver.findElement(By.linkText("Posts (Atom)"));

       
        System.out.println("Is Displayed: " + link.isDisplayed());

       
        System.out.println("Is Enabled: " + link.isEnabled());

        // Capture Link Text
        System.out.println("Link Text: " + link.getText());

        // Capture href value
        System.out.println("Href: " + link.getAttribute("href"));

       
        link.click();

        Thread.sleep(3000);

        // Capture current URL
        System.out.println("Current URL: " + driver.getCurrentUrl());

        driver.quit();
    }
}
