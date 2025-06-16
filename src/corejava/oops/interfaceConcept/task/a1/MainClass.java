package corejava.oops.interfaceConcept.task.a1;

public class MainClass {

	// Create interface Tailor
	// In Tailor interface define abstract method stitch()
	// Create 2 classes 1. Shirt and 2. Pant
	// which provides implementation of stitch()
	// method from Tailor interface
	// Show implementation by using object of
	// Tailor interface in Main Method

	public static void main(String[] args) {
		Tailor t;

		t = new Kurtis();
		t.stitch();

		t = new Top();
		t.stitch();

	}

}
