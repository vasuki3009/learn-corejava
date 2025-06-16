package corejava.oops.objectClass.task.a1;

public class MainClass {
	// Create a POJO class Customer
	// in Customer class create 3 instance variables namely
	// 1. name of type string
	// 2. age of type string
	// create a object of Customer class in main method
	// give the values to the object and
	// show the string value of object in console

	public static void main(String[] args) {
		Customer c = new Customer();
		c.name = "Saranya";
		c.age = 23;
		System.out.println(c);

	}

}
