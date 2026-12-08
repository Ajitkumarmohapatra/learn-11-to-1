package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckBox{

    public static void main(String[] args) {

       
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.tutorialspoint.com/selenium/practice/check-box.php");
        WebElement checkbox = driver.findElement(By.xpath("//input[@id='c_bs_1']"));
        if (checkbox.isSelected()) {
            System.out.println("Checkbox is already selected");
        } else {
            System.out.println("Checkbox is NOT selected");
            checkbox.click();
        }
        if (checkbox.isSelected()) {
            System.out.println("Checkbox is now selected");
        } else {
            System.out.println("Checkbox is still NOT selected");
        }
        driver.quit();
    }
}