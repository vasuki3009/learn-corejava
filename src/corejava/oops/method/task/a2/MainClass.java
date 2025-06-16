package corejava.oops.method.task.a2;

public class MainClass {

	public static void main(String[] args) {
		// Create a class Box which defines 3 instance variables
		// 1. width of type double
		// 2. height of type double
		// 3. depth of type double
		// Define a method printVolume() to calculate volume of Box
		// Write a program and demonstrate with the help of 2 Box objects
		// and print them in console.
		Box b1 = new Box();
		b1.depth = 2.4;
		b1.height = 2.5;
		b1.width = 2.1;
		b1.printVolume();

	}

}
