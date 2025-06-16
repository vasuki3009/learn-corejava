package corejava.oops.inheritance.task.a1;

public class MainClass {
	// create class called SuperClass{}
	// create method called print() in super class
	// create class called SubClass{} and make it child of SuperClass
	// create class called MainClass{}
	// create object of SuperClass and SubClass and execute it.

	public static void main(String[] args) {
		Super s = new Super();
		s.name = "vasuki";
		System.out.println(s.name);
		s.print();

		System.out.println();

		Sub c = new Sub();
		s.name = "saranya";
		System.out.println(s.name);
		c.print();

	}

}
