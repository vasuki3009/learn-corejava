package corejava.oops.exception.example.a1;

import java.util.Scanner;

public class ExceptionExample3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("SCANNER OPENED");

		int x = 0;

		// code with exception handling

		try {
			System.out.print("Enter a number: ");
			x = sc.nextInt();
			System.out.println("The number entered is: " + x);

		} catch (Exception e) {
			System.err.println("YOU HAVE NOT ENTERED A NUMBER");
			e.printStackTrace();
		} finally {
			System.out.println("SCANNER_CLOSED");
			sc.close();
		}

		System.out.println("PROGRAM_FINISHED");

	}

}
