package corejava.basics.ch_14_continue.examples.a1;

public class ContinueWithWhileLoopExample {

	public static void main(String[] args) {
		int number = 1;
		while (number <= 10) {
			System.out.println(number);
			number++;

			if (number == 5) {
				number++;
				continue;
			}


		}
	}

}
