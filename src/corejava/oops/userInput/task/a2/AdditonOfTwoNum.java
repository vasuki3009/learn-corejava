package corejava.oops.userInput.task.a2;

import java.util.Scanner;

//take 2 numbers as input from user
// and print the addition of these 2 numbers in console
// Output Format => 2 + 2 = 4
public class AdditonOfTwoNum {

	public static void main(String[] args) {

		Scanner s = new Scanner(System.in);
		System.out.print("Enter a number 1 :");
		int num1 = s.nextInt();

		System.out.print("Enter a number 2 :");
		int num2 = s.nextInt();

		int sum = num1 + num2;
		System.out.println("Total : " + num1 + " + " + num2 + " = " + sum);

	}

}
