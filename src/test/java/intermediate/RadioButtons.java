package intermediate;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioButtons {

    public static void main(String[] args) throws Exception {

        // Launch browser
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.tutorialspoint.com/selenium/practice/radio-button.php");
        // Locate radio buttons
        WebElement yesRadio = driver.findElement(By.xpath("//input[@value='igottwo']"));
        WebElement impressiveRadio = driver.findElement(By.xpath("//input[@value='igotthree']"));
        // 1. Click "Yes"
        if (!yesRadio.isSelected()) {
            yesRadio.click();
            System.out.println("Yes Radio Button Selected");
        }
        Thread.sleep(3000);
        // 2. Verify selection
        if (yesRadio.isSelected()) {
            System.out.println("Yes is selected");
        }
        impressiveRadio.click();
        System.out.println("Impressive Radio Button Selected");

        Thread.sleep(2000);
        driver.quit();
    }
}