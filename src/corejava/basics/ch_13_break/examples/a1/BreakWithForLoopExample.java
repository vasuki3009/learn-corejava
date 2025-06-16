package corejava.basics.ch_13_break.examples.a1;

public class BreakWithForLoopExample {

	public static void main(String[] args) {
		for (int number = 1; number < 11; number++) {
			System.out.println(number);
			if (number == 5) {
				break;
			}

		}

	}

}
