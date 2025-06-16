package corejava.oops.exception.trycatch.practice.a1;

import java.util.Scanner;

public class TryCatchExample5 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter age :");

		try {
			int a = sc.nextInt();
			if (a >= 18) {
				System.out.println("You are eligible to vote");

			} else {
				System.out.println("You are not eligible to vote");
			}
		} catch (Exception e) {
			System.out.println("Something went wrong");
			e.printStackTrace();
		}

		System.out.println("Program Finished");

	}

}
