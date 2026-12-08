package oopsConcepts;

class Company {

    String companyName = "NettTech India";

    void displayCompany() {
        System.out.println("Company Name: " + companyName);
    }
}

class Tester1 extends Company {

    void testing() {
        System.out.println("Tester is performing Manual and Automation Testing");
    }
}

class Developer extends Company {

    void coding() {
        System.out.println("Developer is writing Java code");
    }
}

public class HierarchicalInheritance {

    public static void main(String[] args) {

       

        Tester1 test1 = new Tester1();
        test1.displayCompany();
        test1.testing();

        Developer d = new Developer();
        d.displayCompany();
        d.coding();
    }
}