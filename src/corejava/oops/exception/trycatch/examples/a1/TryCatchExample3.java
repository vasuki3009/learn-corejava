package corejava.oops.exception.trycatch.examples.a1;

import java.util.Scanner;

public class TryCatchExample3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");

		// code with exception handling
		try {
			int x = sc.nextInt();
			System.out.println("The number entered is: " + x);
		} catch (Exception e) {
			e.printStackTrace();

		}

		System.out.println("PROGRAM_FINISHED");
	}

}
