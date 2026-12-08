package oopsConcepts;

abstract class Browser{
    abstract void launchBrowser();

    void maximizeWindow() {
        System.out.println("Window Maximized");
    }
}
class ChromeBrowser extends Browser
{
    void launchBrowser() {
        System.out.println("Launching Chrome Browser");
    }
}
class FirefoxBrowser extends Browser{
    void launchBrowser() {
        System.out.println("Launching Firefox Browser");
    }
}
public class Abstractionn{
    public static void main(String[] args) {
        ChromeBrowser b= new ChromeBrowser();

     //   b = new ChromeBrowser();
        b.launchBrowser();
        b.maximizeWindow();
         FirefoxBrowser f=new FirefoxBrowser();
        f.launchBrowser();
        f.maximizeWindow();
    }
}
