package corejava.oops.polymorphism.runtime.example.a1;

public class MainClass {
	public static void main(String[] args) {
		Animal a = new Animal(); // Animal reference and object
		Animal d = new Dog(); // Animal reference and Dog object
		Animal c = new Cat(); // Animal reference and Cat object

		// calling the sound method
		a.sound(); // Animal makes sound
		d.sound(); // Bow Bow
		c.sound(); // Meow Meow

		// Run-Time Polymorphism:
		// In the main method, d and c are references of type Animal
		// but point to objects of Dog and Cat, respectively.
		// When sound() method is called on these references,
		// the JVM determines at runtime which version of the sound() method
		// to execute (either Dog's or Cat's), not the Animal's.

		// This is an example of run-time polymorphism
		// where the method to be invoked is determined at runtime based on
		// the actual object that the reference variable points to.

	}

}
