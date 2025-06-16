package corejava.oops.abstraction.task.a2;

public abstract class Bank {

	public String name;

	public double balance = 1000;

	public abstract void transcation(double amount);

	public void getName(String name) {
		this.name = name;
		System.out.println("Welcome " + name + " to Vasuki Bank");
	}

}
