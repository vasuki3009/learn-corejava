package corejava.oops.classAndObjects.task.a2;

public class MainClass {

	public static void main(String[] args) {
		// Create a class Box which defines 3 instance variables
		// 1. width of type double
		// 2. height of type double
		// 3. depth of type double
		// Write program to calculate volume of 2 Box objects
		// and print them in console.

		Box b1 = new Box();
		b1.width = 2.5;
		b1.heigth = 2.6;
		b1.depth = 3.4;
		double v1 = b1.width * b1.heigth * b1.depth;
		System.out.println("Volume of Box 1: " + v1);
		
		Box b2 = new Box();
		b2.width = 3.6;
		b2.heigth = 6.6;
		b2.depth = 4.4;
		double v2 = b2.width * b2.heigth * b2.depth;
		System.out.println("Volume of Box 2: " + v2);
		
		
		

	}

}
