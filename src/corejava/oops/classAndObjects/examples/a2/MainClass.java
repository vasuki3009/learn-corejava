package corejava.oops.classAndObjects.examples.a2;

public class MainClass {

	public static void main(String[] args) {
		Student s1 = new Student();
		s1.name = "Vasuki";
		s1.age = 18;
		System.out.println("Student name is : " + s1.name);
		System.out.println("Student age is : " + s1.age);

		Customer c1 = new Customer();
		c1.name = "Vasuki";
		c1.mobile = 9876543210L;
		c1.city = "Hosur";
		System.out.println("Customer name is : " + c1.name);
		System.out.println("Customer mobile is : " + c1.mobile);
		System.out.println("Customer city is : " + c1.city);

	}

}
