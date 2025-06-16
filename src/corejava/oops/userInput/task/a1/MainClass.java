package corejava.oops.userInput.task.a1;

import java.util.Scanner;

public class MainClass {
	// take name as user input
	// take age as user input
	// display the name and age in the console
	// show the output of name as "Name: John"
	// show the output of age as "Age: 20

	public static void main(String[] args) {

		Scanner s = new Scanner(System.in);
		System.out.println("Enter a name");
		String name = s.nextLine();
		System.out.println("Enter a age:");
		int age = s.nextInt();
		s.close();
		System.out.println("Name :" + name);
		System.out.println("Age :" + age);

	}

}
