package corejava.oops.classAndObjects.task.a1;

public class MainClass {

	public static void main(String[] args) {
		// Create Customer class with 3 instance variables namely
		// 1. "name" of type String
		// 2. "mobile" of type long
		// 3. "city" of type String
		// In Main Class create 2 objects and populate values
		// and print them in console

		Customer c1 = new Customer();
		c1.name = "Saranya";
		c1.mobile = 1234567890;
		c1.city = "Hosur";

		System.out.println("Customer One Details");
		System.out.println("Name: " + c1.name);
		System.out.println("Mobile No: " + c1.mobile);
		System.out.println("City: " + c1.city);

		System.out.println(" ");

		Customer c2 = new Customer();
		c2.name = "Priya";
		c2.mobile = 908765432;
		c2.city = "Salem";

		System.out.println("Customer Two Details");
		System.out.println("Name: " + c2.name);
		System.out.println("Mobile No: " + c2.mobile);
		System.out.println("City: " + c2.city);

	}

}
