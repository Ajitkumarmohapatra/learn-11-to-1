package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplictWaitExample {
	public static void main (String[]args) throws Exception {
		  // Step 1: Launch browser
        WebDriver driver = new ChromeDriver();

        // Step 2: Open URL
        driver.get("https://parabank.parasoft.com/parabank/index.htm");
        driver.manage().window().maximize();

        // Step 3: Create Explicit Wait
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Step 4: Wait for elements
        WebElement loginTitle = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[text()='Customer Login']")));

        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("username")));

        WebElement password = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("password")));

        WebElement loginBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//input[@value='Log In']")));

    /*    // ===============================
        //  getText()
        // ===============================
        String titleText = loginTitle.getText();
        System.out.println("Login Title Text: " + titleText);

        // ===============================
        //  getAttribute()
        // ===============================
        String usernameAttr = username.getAttribute("name");
        System.out.println("Username attribute: " + usernameAttr);

        String buttonValue = loginBtn.getAttribute("value");
        System.out.println("Login Button Value: " + buttonValue);

        // ===============================
        // isDisplayed()
        // ===============================
        System.out.println("Username displayed: " + username.isDisplayed());
        System.out.println("Password displayed: " + password.isDisplayed());

        // ===============================
        //  isEnabled()
        // ===============================
        System.out.println("Username enabled: " + username.isEnabled());
        System.out.println("Login button enabled: " + loginBtn.isEnabled());
	*/
        // Step 5: Perform actions
        username.sendKeys("test");
        password.sendKeys("test");
        loginBtn.submit();
        Thread.sleep(3000);

        // Step 6: Close browser
        driver.quit();
	}

}
