package corejava.oops.userInput.example.a2;

import java.util.Scanner;

//take 2 numbers as input from user
// and print the addition of these 2 numbers in console
// Output Format => 2 + 2 = 4
public class AdditonOfTwoNumUsingMethod2 {

	public static Scanner s = new Scanner(System.in);

	public static void main(String[] args) {
		int num1 = getNumber();
		int num2 = getNumber();

		int sum = add(num1, num2);
		System.out.println("Total : " + num1 + " + " + num2 + " = " + sum);

		closeScanner();
	}

	public static int getNumber() {
		System.out.print("Enter a number:");
		int num = s.nextInt();
		return num;
	}

	public static int add(int num1, int num2) {
		return num1 + num2;
	}

	public static void closeScanner() {
		s.close();
	}

}
