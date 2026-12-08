package oopsConcepts;

abstract class RBI
{
    abstract void interestRate();
    void loan()
    {
        System.out.println("Loan facility available");
    }
}
class SBI extends RBI
{
    void interestRate()
    {
        System.out.println("SBI Interest Rate = 7%");
    }
}
class HDFC extends RBI
{
    void interestRate()
    {
        System.out.println("HDFC Interest Rate = 8%");
    }
}

public class Test
{
    public static void main(String[] args)
    {
        SBI s = new SBI();
        s.interestRate();
        s.loan();

        HDFC h = new HDFC();
        h.interestRate();
    }
}
