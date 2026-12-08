package keyboardactions;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Copy {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.google.com");
        driver.manage().window().maximize();

        WebElement searchBox = driver.findElement(By.name("q"));

        searchBox.sendKeys("Selenium WebDriver");

        Actions act = new Actions(driver);

      //  act.click(searchBox).sendKeys(Keys.chord(Keys.CONTROL, "a")).perform();
        act.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform();
        Thread.sleep(2000);

   //  act.sendKeys(Keys.chord(Keys.CONTROL, "c")).perform();
        act.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).perform();
     Thread.sleep(2000);

     searchBox.clear();
     Thread.sleep(6000);
  //   act.click(searchBox).sendKeys(Keys.chord(Keys.CONTROL, "v")).perform();
     act.click(searchBox).keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();

    }
}

