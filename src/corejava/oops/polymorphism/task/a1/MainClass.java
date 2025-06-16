package corejava.oops.polymorphism.task.a1;

public class MainClass {
	// Create interface Shape
	// create a method draw() and provide implementation.
	// create another 2 classes namely Circle and Square
	// override draw() method in these classes
	// and demonstrate Polymorphism
	// using single object of Shape class

	public static void main(String[] args) {
		Shape s;

		s = new Circle();
		s.draw();

		s = new Square();
		s.draw();

	}

}
