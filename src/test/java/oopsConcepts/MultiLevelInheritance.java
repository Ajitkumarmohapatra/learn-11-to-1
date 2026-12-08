package oopsConcepts;

class Vehicle {
 String brand;

 Vehicle(String brand) {
     this.brand = brand;
 }
 void start() {
     System.out.println(brand + " vehicle is starting.");
 }
}

class Car extends Vehicle {
 Car(String brand) {
     super(brand);
 }
 void drive() {
     System.out.println(brand + " car is driving.");
 }
}

class ElectricCar extends Car {
 ElectricCar(String brand) {
     super(brand);
 }
 void charge() {
     System.out.println(brand + " electric car is charging.");
 }
}

public class MultiLevelInheritance {
 public static void main(String[] args) {

     ElectricCar ec = new ElectricCar("Tesla");

     ec.start();   // from Vehicle
     ec.drive();   // from Car
     ec.charge();  // from ElectricCar
 }
}
