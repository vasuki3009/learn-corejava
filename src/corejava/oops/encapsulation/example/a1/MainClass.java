package corejava.oops.encapsulation.example.a1;

public class MainClass {

	public static void main(String[] args) {
		Student s1 = new Student();
		s1.setName("Vasuki");
		s1.setAge(18);
		System.out.println("Student name: " + s1.getName());
		System.out.println("Student age: " + s1.getAge());

	}

}
