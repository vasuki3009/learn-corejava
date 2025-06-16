package corejava.basics.ch_12_switch.examples.a1;

import java.util.Scanner;

public class SwitchWithStringUsingUserInput {

	public static void main(String[] args) {
		// Write a program based on Month Name it should print no of days for that month
		// JAN - 31
		Scanner scanner = new Scanner(System.in);
		String month;
		System.out.print("Enter month name first 3 leters");
		month = (scanner.nextLine()).toUpperCase();
		scanner.close();
		switch (month) {
		case "JAN", "MAR", "MAY", "JULY", "AUG", "OCT", "DEC":
			System.out.print(month + " : " + 31 + " days");
			break;
		case "APR", "JUNE", "SEP", "NOV":
			System.out.print(month + " : " + 31 + " days");
			break;
		case "FEB":
			System.out.print(month + " : " + 28 + " days");
			break;
		default:
			System.out.println("Enter only starting 3 letters of the month");

		}

	}

}
