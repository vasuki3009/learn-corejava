package corejava.basics.ch_11_loops.do_while_loop;

// do while loop will be executed at least once
// irrespective of the condition

public class DoWhileLoopExample {

	// print numbers from 1 to 5

	public static void main(String[] args) {
		int number = 1;
		do {
			System.out.println(number); // 1
			number++; // 2
		} while (number < 6);
	}

}
