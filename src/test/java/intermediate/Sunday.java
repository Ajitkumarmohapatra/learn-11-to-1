package intermediate;

public class Sunday {
	
	void sleep() {
		
		System.out.println("This is the sleep method .");
	}
	Sunday(){
		System.out.println(" this is the default constructor ........");
		
		
		
	}
	
	public static void main(String[]args) {
		System.out.println("This is the main method ..........");
		new Sunday();
		
		Sunday s = new Sunday();
		s.sleep();
	}

}
