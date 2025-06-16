package corejava.oops.userInput.practice;

import java.util.Scanner;

public class MainClass {

	public static void main(String[] args) {

		Scanner s = new Scanner(System.in);
		System.out.print("Enter a number : ");
		int num = s.nextInt();
		System.out.println("Number you entered:" + num);
	}

}
