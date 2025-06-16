package corejava.oops.polymorphism.example.a2;

public class MainClass {

	public static void main(String[] args) {
		Zomato z;

		z = new GooglePay();
		z.payment();

		z = new Phonepy();
		z.payment();

	}

}
