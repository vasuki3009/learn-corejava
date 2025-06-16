package corejava.oops.abstraction.task.a2;

public class MainClass {
	// Create abstract class Bank
	// In Bank class create abstract method transaction()
	// which takes amount of type double as parameter
	// In Bank class create concrete method getName()
	// which takes name of type string as parameter
	// Provide implementation of transaction method
	// in 2 different classes namely 1. Deposit 2. Withdrawl
	// Show implementation using objects in Main Class

	public static void main(String[] args) {
		Bank b;

		b = new Deposit();
		b.getName("Vasuki");
		b.transcation(300.45);

		b = new Withdrawl();
		b.getName("Vasuki");
		b.transcation(1200);

	}

}
