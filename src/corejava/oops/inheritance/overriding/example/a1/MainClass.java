package corejava.oops.inheritance.overriding.example.a1;

public class MainClass {

	public static void main(String[] args) {
		Animal a = new Animal();
		a.sound();
		a.eat();

		Dog d = new Dog();
		d.sound();
		d.eat();

		Cat c = new Cat();
		c.sound();
		c.eat();

	}

}
