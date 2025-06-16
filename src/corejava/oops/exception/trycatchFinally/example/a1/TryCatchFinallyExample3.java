package corejava.oops.exception.trycatchFinally.example.a1;

import java.util.Scanner;

public class TryCatchFinallyExample3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");

		// code without exception handling

		int x = sc.nextInt();
		System.out.println("The number entered is: " + x);
		System.out.println("PROGRAM_FINISHED");

		sc.close();
	}

}
