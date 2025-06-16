package corejava.oops.polymorphism.example.a1;

public class MainClass {
	public static void main(String[] args) {
		Employee e = new Employee();
		e.name = "Charu";

		Manager m = new Manager();
		m.name = "Niranjana";

		Clerk c = new Clerk();
		c.name = "Priya";

		printEmployee(e);
		printEmployee(m);
		printEmployee(c);

		printManager(m);
//		printManager(e);
//		printManager(c);

		printClerk(c);
//		printClerk(e);
//		printClerk(m);

	}

	public static void printEmployee(Employee e) {
		System.out.println("Employee name: " + e.name);
	}

	public static void printManager(Manager m) {
		System.out.println("Manager name: " + m.name);
	}

	public static void printClerk(Clerk c) {
		System.out.println("Clerk name: " + c.name);
	}

}
