package oopsConcepts;

class Animal12 {
 void eat() {
     System.out.println("This animal eats food");
 }
}
//Subclass 1
class Dog11 extends Animal12 {
 void bark() {
     System.out.println("Dog barks");
 }
}
//Subclass 2
class Cat23 extends Animal12 {
 void meow() {
     System.out.println("Cat meows");
 }
}
public class hierarchial{
 public static void main(String[] args) {
     Dog11 d = new Dog11();
     d.eat();   // inherited
     d.bark();  // own method

     Cat23 c = new Cat23();
     c.eat();   // inherited
     c.meow();  // own method
 }
}
