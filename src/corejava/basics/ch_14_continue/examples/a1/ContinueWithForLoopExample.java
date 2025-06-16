package corejava.basics.ch_14_continue.examples.a1;

public class ContinueWithForLoopExample {

	public static void main(String[] args) {
		for (int number = 1; number <= 10; number++) {

			if (number == 5) {
//				number++;
				continue;
			}
			System.out.println(number);
//			number++;
		}

	}

}
