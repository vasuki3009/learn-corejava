package corejava.basics.ch_03_variable.examples.a1;

public class VariableExample4 {

	public static void main(String[] args) {
		String subject; // declaration
//		System.out.println(subject); // throw error
		// String variable will have null value if not initialized

		subject = "java"; // initialization
		System.out.println(subject); // java

		int number; // declaration
//		System.out.println(number); // throw error
		// int variable will have 0 (zero) value if not initialized

		number = 100; // initialization
		System.out.println(number);
	}

}
