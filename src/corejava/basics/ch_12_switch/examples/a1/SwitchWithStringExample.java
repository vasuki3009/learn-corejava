package corejava.basics.ch_12_switch.examples.a1;

import java.util.Scanner;

public class SwitchWithStringExample {

	public static void main(String[] args) {
		// Write a program based on Month Name it should print no of days for that month
		// JAN - 31

		String month = "jan";
		System.out.println("Enter only starting 3 letters of the month");
		switch (month.toUpperCase()) {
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
