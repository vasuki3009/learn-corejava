package corejava.basics.ch_11_loops.while_loop;

public class WhileLoopExample {

	public static void main(String[] args) {
		// print numbers from 1 to 5

		int number = 1;

		while (number < 6) {
			System.out.print(number + ", "); // 1 2 3 4 5
			// number = number + 1;
			number++; // 2 3 4 5 6
		}
	}
}
