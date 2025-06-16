package corejava.basics.ch_07_operators.assignment.examples.a2;

public class PostIncrementExample {

	public static void main(String[] args) {
		// Post Increment - number++
		// the current value of number is used first
		// then incremented by 1

		int number = 5;
		int result = number++;
		// number value (5) is assigned to result first
		// then incremented to (6)
		System.out.println("result: " + result); // 5
		System.out.println("number: " + number); // 6
	}

}
