package corejava.record.example.a1;

public class MainClass {

	public static void main(String[] args) {
		PersonClass p1 = new PersonClass("Darshan", 30);
		System.out.println("Person name: " + p1.getName());
		System.out.println("Person age: " + p1.getAge());
		System.out.println(p1);

		PersonRecord p2 = new PersonRecord("Pranathi", 21);
		System.out.println("Person name: " + p2.name());
		System.out.println("Person age: " + p2.age());
		System.out.println(p2);

	}

}
