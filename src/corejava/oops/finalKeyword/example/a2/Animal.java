package corejava.oops.finalKeyword.example.a2;

// final class cannot be inherited

//public final class Animal {

public class Animal {

	public String name;
	public String color;

	public  final void eat() {
		System.out.println("Animal is eating");
	}

	public void sound() {
		System.out.println("Animal make sound");
	}

}
