package corejava.basics.ch_10_IfAndElse.examples.a1;

public class IfAndElseExample1 {

	// IF AND ELSE
	// Control Statements

	public static void main(String[] args) {

		if (true) {
			// TRUE => if block
			System.out.println("1: CONDITION IS TRUE");
		} else {
			// FALSE => else block
			System.out.println("1: CONDITION IS FALSE");
		}

		if (false) {
			// TRUE => if block
			System.out.println("2: CONDITION IS TRUE");
		} else {
			// FALSE => else block
			System.out.println("2: CONDITION IS FALSE");
		}

		// this is not a best practice
		if (true)
			System.out.println("3: TRUE"); // TRUE => if block
		System.out.println("3: ANYTHING");

		if (false)
			System.out.println("4: TRUE"); // if block
		System.out.println("4: ANYTHING");

	}

}
