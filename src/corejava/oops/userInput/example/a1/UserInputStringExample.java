package corejava.oops.userInput.example.a1;

import java.util.Scanner;

public class UserInputStringExample {

	public static void main(String[] args) {

		Scanner s = new Scanner(System.in);
		System.out.print("Enter your name : ");
		String name = s.nextLine();
		System.out.println("Entered name :" + name);
		s.close();

	}

}
