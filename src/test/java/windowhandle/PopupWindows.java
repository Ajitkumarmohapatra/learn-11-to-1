package windowhandle;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PopupWindows {

    public static void main(String[] args) throws Exception {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
     //   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://testautomationpractice.blogspot.com/");

        String parentWindow = driver.getWindowHandle();
        System.out.println(parentWindow);
        System.out.println(driver.getWindowHandles().size());

        driver.findElement(By.xpath("//button[text()='Popup Windows']")).click();
        Thread.sleep(3000);
        System.out.println(driver.getWindowHandles());
        System.out.println(driver.getWindowHandles().size());
        driver.switchTo().window(driver.getWindowHandles().toArray()[1].toString());
        driver.manage().window().maximize();
        System.out.println(driver.getTitle());
        
        WebElement ele=driver.findElement(By.xpath("//small[@class='text-white']"));
        ((org.openqa.selenium.interactions.Locatable)ele).getCoordinates().inViewPort();
        
        System.out.println("success  text white ");
        Thread.sleep(3000);
        driver.manage().window().minimize();
        Thread.sleep(3000);


        driver.switchTo().window(driver.getWindowHandles().toArray()[1].toString());
        driver.manage().window().maximize();
        System.out.println(driver.getTitle());
        
        
           
        driver.switchTo().window(driver.getWindowHandles().toArray()[0].toString());
        driver.findElement(By.xpath("//input[@type='file']")).sendKeys("C:\\Users\\AJIT KUMAR\\Downloads\\sample1.txt");
        System.out.println("success");
        
        
        driver.switchTo().window(driver.getWindowHandles().toArray()[2].toString());
        driver.manage().window().maximize();
        System.out.println(driver.getTitle());
        

     /*   Set<String> allWindows = driver.getWindowHandles();

        for(String window : allWindows)
        {
            if(!window.equals(parentWindow))
            {   
                driver.switchTo().window(window);

                System.out.println("Child Title: " + driver.getTitle());

                driver.close();
        
            }
        }

        driver.switchTo().window(parentWindow);

        System.out.println("Parent Title: " + driver.getTitle());
*/
        driver.quit();
    }
}
