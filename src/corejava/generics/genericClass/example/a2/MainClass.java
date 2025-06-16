package corejava.generics.genericClass.example.a2;

public class MainClass {

	public static void main(String[] args) {
		GenericPrinter<String> stringPrinter = new GenericPrinter<>("python");
		stringPrinter.print();

		GenericPrinter<Integer> integerPrinter = new GenericPrinter<>(10);
		integerPrinter.print();

		GenericPrinter<Double> doublePrinter = new GenericPrinter<>(10.5);
		doublePrinter.print();

		Vehicle v1 = new Vehicle();
		v1.type = "TWO WHEELER";

		GenericPrinter<Vehicle> vehiclePrinter = new GenericPrinter<>(v1);
		vehiclePrinter.print();

	}

}
