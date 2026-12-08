package oopsConcepts;
class Employee{
	String cmpny="Tcs";
	int salry=45000;
	Employee(){
		System.out.println("Employee constructor is called .");
	}
	void work() {
		System.out.println("Employee is working .");
	}
	void Display() {
		System.out.println("Employee is working on :"+cmpny);
		System.out.println("Employee salary is :"+salry);		
	}
	
}
class Tester extends Employee{
	String tool="Selenium with java";
	Tester(){
		System.out.println("Tester constructor is called .");
	}
	void work() {
		System.out.println("Tester is doing automation testing");
	}
	void automationTool() {
		System.out.println("using tool :"+tool);
	}
}
public class Inheritance_example {
	
	public static void main(String[]args) {
		Tester t = new Tester();		
		t.Display();
		t.work();
		t.automationTool();
		t.work();
		
	}

}
