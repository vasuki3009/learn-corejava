package corejava.oops.encapsulation.task.a1;

public class MainClass {
	// Create a Customer class
	// Create 2 instance variables
	// 1.name of type of String
	// 2. city of type of String
	// Implement encapsulation in Customer class
	// In main method create 2 objects of Customer class
	// to demonstrate encapsulation

	public static void main(String[] args) {
		Customer c = new Customer();
		c.setName("Saranya");
		c.setCity("Hosur");
		System.out.println("Customer name is : " + c.getName());
		System.out.println("Customer city is : " + c.getCity());

	}

}
