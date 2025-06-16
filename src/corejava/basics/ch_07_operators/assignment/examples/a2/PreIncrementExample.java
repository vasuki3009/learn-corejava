package corejava.basics.ch_07_operators.assignment.examples.a2;

public class PreIncrementExample {

	public static void main(String[] args) {
		// Pre-Increment - ++number
		// the value of number is incremented by 1 first
		// before using it.

		int number = 5;
		int result = ++number;
		// number value (5) is incremented to (6) first
		// then assigned to result
		System.out.println("result: " + result); // 6
		System.out.println("number: " + number); // 6
	}

}
