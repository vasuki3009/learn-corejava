package corejava.record.practice.a1;

public class MainClass {

	public static void main(String[] args) {
		StudentClass s1 = new StudentClass("Vasuki", "Salem");
		System.out.println(s1);
		System.out.println("Student name: " + s1.getName());
		System.out.println("Student city: " + s1.getCity());
		System.out.println(s1.hashCode());

		StudentRecord s2 = new StudentRecord("Aaliya", "Hosur");
		System.out.println(s2);
		System.out.println("Student name: " + s2.name());
		System.out.println("Student city: " + s2.city());
		System.out.println(s2.hashCode());

	}

}
