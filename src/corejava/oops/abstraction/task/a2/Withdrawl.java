package corejava.oops.abstraction.task.a2;

public class Withdrawl extends Bank {

	@Override
	public void transcation(double amount) {
		if (balance >= amount) {
			balance = balance - amount;
			System.out.println("Amount Rs." + amount + " withdrawn from account");
			System.out.println("New balance is: " + balance);

		} else {
			System.out.println("Insufficient Balance");
		}

	}

}
