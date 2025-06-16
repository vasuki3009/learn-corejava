package corejava.oops.finalKeyword.example.a4;

public class MainClass {

	public static final double PI = 3.14159;

	public static void main(String[] args) {
		double pi = 3.14159;
		pi = 9;
		System.out.println(pi);

		final double PI = 3.14159;
//		PI = 9;
		System.out.println("Value of Local Variable PI " + PI);

		printPi();
	}

	public static void printPi() {
		System.out.println("Value of Global Variable PI " + PI);
	}

}
