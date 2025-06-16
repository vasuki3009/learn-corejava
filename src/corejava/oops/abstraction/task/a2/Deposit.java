package corejava.oops.abstraction.task.a2;

public class Deposit extends Bank {

	@Override
	public void transcation(double amount) {
		balance = balance + amount;
		System.out.println("Deposited Rs." + amount);
		System.out.println("New balance is Rs." + balance);
	}

}
