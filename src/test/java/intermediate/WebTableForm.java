package intermediate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebTableForm {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://www.tutorialspoint.com/selenium/practice/webtables.php");

        // Click Add button
        driver.findElement(By.xpath("//button[text()='Add']")).click();

        Thread.sleep(2000);

        
        WebElement firstNameLabel = driver.findElement(By.xpath("//label[text()='First Name:']"));
        WebElement lastNameLabel = driver.findElement(By.xpath("//label[text()='Last Name:']"));
        WebElement emailLabel = driver.findElement(By.xpath("//label[text()='Email:']"));
        WebElement ageLabel = driver.findElement(By.xpath("//label[text()='Age:']"));
        WebElement salaryLabel = driver.findElement(By.xpath("//label[text()='Salary:']"));
        WebElement deptLabel = driver.findElement(By.xpath("//label[text()='Department:']"));

       
        System.out.println(firstNameLabel.getText());
        System.out.println(lastNameLabel.getText());
        System.out.println(emailLabel.getText());
        System.out.println(ageLabel.getText());
        System.out.println(salaryLabel.getText());
        System.out.println(deptLabel.getText());

       
        WebElement firstName = driver.findElement(By.id("firstname"));
        WebElement lastName = driver.findElement(By.id("lastname"));
        WebElement email = driver.findElement(By.id("email"));
        WebElement age = driver.findElement(By.id("age"));
        WebElement salary = driver.findElement(By.id("salary"));
        WebElement department = driver.findElement(By.id("deparment"));

     
        firstName.sendKeys("Ajit");
        lastName.sendKeys("Kumar");
        email.sendKeys("ajit@test.com");
        age.sendKeys("2500");
        salary.sendKeys("50000555555555555555555555555555555");
        department.sendKeys("QA");

       
        System.out.println(firstName.getAttribute("value"));
        System.out.println(lastName.getAttribute("value"));
        System.out.println(email.getAttribute("value"));
        System.out.println(age.getAttribute("value"));
        System.out.println(salary.getAttribute("value"));
        System.out.println(department.getAttribute("value"));

        driver.quit();
    }
}
