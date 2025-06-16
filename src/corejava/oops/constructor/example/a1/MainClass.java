package corejava.oops.constructor.example.a1;

public class MainClass {

	public static void main(String[] args) {
		Student s1 = new Student();
		System.out.println("Student name: " + s1.name);

		Student s2 = new Student("Vasuki");
		System.out.println("Student name: " + s2.name);

	}

}
