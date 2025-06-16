package corejava.oops.superkeyword.example.a2;

public class Animal {
	public int age;
	public String name;

	public Animal() {
	}

	public Animal(int age, String name) {
		this.age = age;
		this.name = name;
	}

	public void makeNoise() {
		System.out.println("Hello I am an animal");
	}

	public void eat() {
		System.out.println("much much");
	}

	private void doSomethingPrivate() {
		System.out.println("Hey This method is private");
	}
}
