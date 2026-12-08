package tests;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChildCheckBox {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.tutorialspoint.com/selenium/practice/check-box.php");

        Thread.sleep(2000);

        // Step 1: Expand Main Level 1
        WebElement expandMain = driver.findElement(
                By.xpath("//body/main/div[@class='container']/div[@class='row d-flex justify-content-center logindiv bg-white rounded']/div[@class='col-md-8 col-lg-8 col-xl-8']/div[@class='tree_main']/ul[@id='bs_main']/li[@id='bs_1']/span[1]"));
        expandMain.click();

        Thread.sleep(2000);

        // Step 2: Locate Sub Level 1 checkbox
        WebElement subLevel1 = driver.findElement(
                By.xpath("//input[@id='c_bf_1']"));

        // Step 3: Select Sub Level 1 using isSelected()
        if (!subLevel1.isSelected()) {
            subLevel1.click();
            System.out.println("Sub Level 1 selected");
        }

        // Step 4: Locate Sub Level 2 checkbox
        WebElement subLevel2 = driver.findElement(
                By.xpath("//input[@id='c_bf_2']"));

        // Step 5: Select Sub Level 2 using isSelected()
        if (!subLevel2.isSelected()) {
            subLevel2.click();
            System.out.println("now selected ");
        }

        // Optional: Verify
        if (subLevel1.isSelected() && subLevel2.isSelected()) {
            System.out.println("Both sub checkboxes are selected");
        }

        driver.quit();
    }
}