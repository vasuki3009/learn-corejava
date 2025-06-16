package corejava.oops.staticKeyword.field;

public class MainClass {

	public static void main(String[] args) {

		Customer.city = "Hosur";
		System.out.println(Customer.city);

		Customer.city = "Salem";
		System.out.println(Customer.city);

		// we should not use object / reference variable to refer static fields
//		Customer c = new Customer();
//		c.city = "Bangalore";
//		System.out.println(c.city);

	}

}
