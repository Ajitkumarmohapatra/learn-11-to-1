package oopsConcepts;

abstract class FoodDeliveryApp
{
    abstract void placeOrder();

    void trackOrder()
    {
        System.out.println("Tracking order...");
    }
}
class Swiggy extends FoodDeliveryApp
{
    void placeOrder()
    {
        System.out.println("Order placed through Swiggy");
    }
}
class Zomato extends FoodDeliveryApp
{
    void placeOrder()
    {
        System.out.println("Order placed through Zomato");
    }
}
public class Test2
{
    public static void main(String[] args)
    {
        Swiggy s = new Swiggy();
        s.placeOrder();
        s.trackOrder();

        Zomato z = new Zomato();
        z.placeOrder();
    }
}
