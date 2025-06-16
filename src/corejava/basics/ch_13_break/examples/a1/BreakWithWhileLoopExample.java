package corejava.basics.ch_13_break.examples.a1;

public class BreakWithWhileLoopExample {

	// print numbers from 1 to 10
	// but after printing 5 it should exit the loop

	public static void main(String[] args) {
		int number = 1;
		while (number < 11) {
			System.out.println(number); // 1 2 3 4 5
			number++; // 1 2 3 4 5 6
			if(number == 6) {
				break;
			}
			
		}
	}

}
