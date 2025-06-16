package corejava.oops.constructor.task.a1;

public class MainClass {
	// create pojo class employee
	// 2 instance variable
	// string name
	// string city
	// all the possible constructors
	// create objects using all the constructors in main class
	// execute and show the output

	public static void main(String[] args) {
		Employee e = new Employee();
		System.out.println("Employee name and city is : " + e.name + " " + e.city);

		System.out.println();

		Employee e2 = new Employee("Charu");
		System.out.println("Employee name is : " + e2.name);

		System.out.println();

		Employee e1 = new Employee("Meena", "Hosur");
		System.out.println("Employee name is : " + e1.name);
		System.out.println("Employee city is : " + e1.city);

	}

}
