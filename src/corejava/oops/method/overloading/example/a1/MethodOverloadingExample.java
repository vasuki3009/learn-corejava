package corejava.oops.method.overloading.example.a1;

public class MethodOverloadingExample {

	public static void main(String[] args) {
		printData();
	}

	public static void printData() {
		String name = "vasuki";
		System.out.println(name);
	}

	public static void printData(String name) {
		System.out.println(name);
	}
	
	public static void printData(int age) {
		System.out.println(age);
	}

	public static void printData(String name, int age) {
		System.out.println(name + age);
	}
	
	public static void printData(int age, String name ) {
		System.out.println(name + age);
	}

}
