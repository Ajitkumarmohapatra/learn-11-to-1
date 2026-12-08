package oopsConcepts;



interface EmailNotification
{
    void sendEmail();
}

interface SMSNotification
{
    void sendSMS();
}

public class InterfaceExample implements EmailNotification, SMSNotification
{
    public void sendEmail()
    {
        System.out.println("Email Sent");
    }

    public void sendSMS()
    {
        System.out.println("SMS Sent");
    }

    public static void main(String[] args)
    {
        InterfaceExample obj = new InterfaceExample();

        obj.sendEmail();

        obj.sendSMS();
    }
}