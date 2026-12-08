package selenium_element_action_method;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectClassAllMethods {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
        driver.manage().window().maximize();

        driver.get("https://testautomationpractice.blogspot.com/");

        // Locate the dropdown
        Select country = new Select(driver.findElement(By.id("country")));

        //====================================================
        // 1. selectByVisibleText()
        //====================================================
        country.selectByVisibleText("India");
        System.out.println("Selected By Visible Text : India");

        Thread.sleep(2000);

        //====================================================
        // 2. selectByValue()
        //====================================================
        country.selectByValue("uk");
        System.out.println("Selected By Value : uk");

        Thread.sleep(2000);

        //====================================================
        // 3. selectByIndex()
        //====================================================
        country.selectByIndex(3);
        System.out.println("Selected By Index : 3");

        Thread.sleep(2000);

        //====================================================
        // 4. getOptions()
        //====================================================
        List<WebElement> options = country.getOptions();

        System.out.println("All Countries:");
        for (WebElement option : options) {
            System.out.println(option.getText());
        }

        //====================================================
        // 5. getAllSelectedOptions()
        //====================================================
        List<WebElement> selectedOptions = country.getAllSelectedOptions();

        System.out.println("Selected Option(s):");
        for (WebElement option : selectedOptions) {
            System.out.println(option.getText());
        }

        //====================================================
        // 6. getFirstSelectedOption()
        //====================================================
        System.out.println("\nFirst Selected Option : "
                + country.getFirstSelectedOption().getText());

        //====================================================
        // 7. isMultiple()
        //====================================================
        System.out.println("Is Multiple Dropdown ? "+ country.isMultiple());

        //====================================================
        // 8. deselectAll()
        //====================================================
        if (country.isMultiple()) {
            country.deselectAll();
            System.out.println("All options deselected.");
        } else {
            System.out.println("deselectAll() cannot be used on a single-select dropdown.");
        }

        //====================================================
        // 9. deselectByVisibleText()
        //====================================================
        if (country.isMultiple()) {
            country.deselectByVisibleText("India");
        } else {
            System.out.println("deselectByVisibleText() works only for multi-select dropdown.");
        }

        //====================================================
        // 10. deselectByValue()
        //====================================================
        if (country.isMultiple()) {
            country.deselectByValue("uk");
        } else {
            System.out.println("deselectByValue() works only for multi-select dropdown.");
        }

        //====================================================
        // 11. deselectByIndex()
        //====================================================
        if (country.isMultiple()) {
            country.deselectByIndex(3);
        } else {
            System.out.println("deselectByIndex() works only for multi-select dropdown.");
        }

        Thread.sleep(3000);
        driver.quit();
    }
}