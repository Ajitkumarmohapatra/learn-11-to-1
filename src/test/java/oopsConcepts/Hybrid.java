package oopsConcepts;

interface TestExecution
{
    void executeTest();
}
interface Screenshot extends TestExecution
{
    void takeScreenshot();
}
interface Reporting extends TestExecution
{
    void generateReport();
}
class AutomationFramework implements Screenshot, Reporting
{
    public void executeTest()
    {
        System.out.println("Executing Test Case");
    }
    public void takeScreenshot()
    {
        System.out.println("Taking Screenshot");
    }
    public void generateReport()
    {
        System.out.println("Generating Report");
    }
}
public class Hybrid{
    public static void main(String[] args)
    {
        AutomationFramework af = new AutomationFramework();
        af.executeTest();
        af.takeScreenshot();
        af.generateReport();
    }
}
