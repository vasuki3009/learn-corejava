package corejava.generics.genericClass.example.a1;

public class MainClass {
	public static void main(String[] args) {
		IntegerPrinter ip = new IntegerPrinter(10);
		ip.print();

		DoublePrinter dp = new DoublePrinter(10.5);
		dp.print();

		StringPrinter sp = new StringPrinter("java");
		sp.print();

	}
}
