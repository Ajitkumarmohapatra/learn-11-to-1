package uploadfile;
import java.util.Arrays;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MultipleFile {

    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://testautomationpractice.blogspot.com/");

        WebElement ele =
                driver.findElement(By.xpath("//input[@multiple]"));

//        ele.sendKeys(
//                "C:\\Users\\AJIT KUMAR\\Downloads\\sample1.txt\n" +
//                "C:\\Users\\AJIT KUMAR\\Downloads\\Tutorial 31.pdf"
//        );
        ele.sendKeys("C:\\Users\\AJIT KUMAR\\Downloads\\june21.docx");
        ele.sendKeys("C:\\Users\\AJIT KUMAR\\Downloads\\Docker_Theory_for_Selenium_Testers.pdf");
        driver.findElement(
                By.xpath("//button[text()='Upload Multiple Files']"))
                .click();

        // Capture upload message
        String actualMessage =
                driver.findElement(By.id("multipleFilesStatus")).getText();

        System.out.println(actualMessage);

        // Expected files
        String[] expectedFiles = { "june21.docx","Docker_Theory_for_Selenium_Testers.pdf"};

        // Validation
        for (String file : expectedFiles) {

            Assert.assertTrue(
                    actualMessage.contains(file),
                    file + " is not uploaded successfully");

            System.out.println(file + " validated successfully");
        }

        System.out.println("All Files Uploaded Successfully");
        
        driver.close();
    }
}