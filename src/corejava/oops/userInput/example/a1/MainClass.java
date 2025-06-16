package corejava.oops.userInput.example.a1;

import java.util.Scanner;

public class MainClass {

	public static void main(String[] args) {

		Scanner s = new Scanner(System.in);
		System.out.print("Enter number: ");
		int number = s.nextInt();
		System.out.println("The number entered is: " + number);
		s.close();

	}

}
