package corejava.oops.constructor.task.a1;

public class MainClassCustomer {
	// Create a POJO Class Customer
	// Instance variable "name" of type String
	// Instance variable "age" of type int
	// Create a No Argument Constructor
	// In it, Give some default values for name and age
	// Create a Constructor with 1 parameter of each instance variable
	// Create a Constructor with 2 parameters
	// In Main class create objects for execution
	public static void main(String[] args) {
		Customer c = new Customer();
		System.out.println("Customer name and age is : " + c.name + " " + c.age);

		System.out.println();

		Customer c1 = new Customer("Charu");
		System.out.println("Customer name is : " + c1.name);

		System.out.println();

		Customer c2 = new Customer(19);
		System.out.println("Customer age is : " + c2.name);

		System.out.println();

		Customer c3 = new Customer("Anu", 20);
		System.out.println("Customer name is : " + c3.name);
		System.out.println("Customer age is : " + c3.age);

	}

}
