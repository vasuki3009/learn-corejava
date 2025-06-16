package corejava.oops.method.parameters.task.a2;

public class MainClass {
	// Create a POJO class "Dog"
	// Define 2 instance variables in Dog class
	// 1. name of type string
	// 2. age of type int
	// in main class create static method printDog()
	// which takes name and age as parameters

	public static void main(String[] args) {
		printDog("Sweety", 8);
		printDog("Scoobie", 2);
	}

	public static void printDog(String dogname, int dogage) {
		Dog d1 = new Dog();
		d1.name = dogname;
		d1.age = dogage;
		System.out.println("Dog name is : " + d1.name);
		System.out.println("Dog age is : " + d1.age);
	}

//	public static void printDog1(String dogname, int dogage) {
//		Dog d2 = new Dog();
//		d2.name = dogname;
//		d2.age = dogage;
//		System.out.println("Dog name is : " + d2.name);
//		System.out.println("Dog age is : " + d2.age);
//	}
}
