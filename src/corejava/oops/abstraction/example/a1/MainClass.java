package corejava.oops.abstraction.example.a1;

public class MainClass {

	public static void main(String[] args) {
		Zomato z;
//		z = new Zomato();
		// we cannot use abstract class to initialize the object
		

		z = new GooglePay();
		z.food();
		z.payment();

		z = new PhonePe();
		z.food();
		z.payment();

	}

}
