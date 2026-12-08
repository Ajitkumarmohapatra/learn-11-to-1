package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ValidationsMethods {
	
	public static void main(String[]args) {
		
		 // Step 1: Launch browser
        WebDriver driver = new ChromeDriver();

        // Step 2: Apply Implicit Wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Step 3: Open URL
        driver.get("https://parabank.parasoft.com/parabank/index.htm");
        driver.manage().window().maximize();

        // Step 4: Locate elements
        WebElement loginTitle = driver.findElement(By.xpath("//h2[text()='Customer Login']"));
        WebElement username = driver.findElement(By.name("username"));
        WebElement password = driver.findElement(By.name("password"));
        WebElement loginBtn = driver.findElement(By.xpath("//input[@value='Log In']"));

        
        //  getText()
        // ===============================
        String titleText = loginTitle.getText();
        System.out.println("Login Title Text: " + titleText);

        // ===============================
        //  getAttribute()
        // ===============================
        String usernamePlaceholder = username.getAttribute("name");
        System.out.println("Username attribute (name): " + usernamePlaceholder);

        String buttonValue = loginBtn.getAttribute("value");
        System.out.println("Login Button Value: " + buttonValue);

        // ===============================
        // isDisplayed()
        // ===============================
        boolean isUserDisplayed = username.isDisplayed();
        System.out.println("Username displayed: " + isUserDisplayed);

        boolean isPasswordDisplayed = password.isDisplayed();
        System.out.println("Password displayed: " + isPasswordDisplayed);

        // ===============================
        // isEnabled()
        // ===============================
        boolean isUserEnabled = username.isEnabled();
        System.out.println("Username enabled: " + isUserEnabled);

        boolean isLoginEnabled = loginBtn.isEnabled();
        System.out.println("Login button enabled: " + isLoginEnabled);

        // Step 5: Send data (optional)
        username.sendKeys("vinay0909");
        password.sendKeys("vinay0909");

        // Step 6: Close browser
        driver.quit();
	}

}
