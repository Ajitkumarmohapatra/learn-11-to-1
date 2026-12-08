package oopsConcepts;


class Animal {
 String name;
 int age;

 Animal(String name, int age) {
     this.name = name;
     this.age = age;
 }

 void eat() {
     System.out.println(name + " is eating.");
 }

 void sleep() {
     System.out.println(name + " is sleeping.");
 }
}

//Child class inheriting from Animal
class Dog extends Animal {
 String breed;

 Dog(String name, int age, String breed) {
     super(name, age); // parent constructor
     this.breed = breed;
 }

 void bark() {
     System.out.println(name + " is barking!");
 }

 
 void eat() {
	 super.eat();
     System.out.println(name + "  is eating dog food.");
 }
}

//Main class
public class SingleInheritance {
 public static void main(String[] args) {
     Dog dog = new Dog("Buddy", 3, "Labrador");

     // Accessing parent class methods
     dog.eat();    // Overridden method
     dog.sleep();  // Inherited method

     // Accessing child class method
     dog.bark();

     // Accessing fields
     System.out.println("Name: " + dog.name);
     System.out.println("Age: " + dog.age);
     System.out.println("Breed: " + dog.breed);
 }
}