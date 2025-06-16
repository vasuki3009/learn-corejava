package corejava.oops.finalKeyword.example.a3;

public class MainClass {

	public static void main(String[] args) {
		Dog d1 = new Dog();
		d1.color = "Brown";
		d1.name = "Marsh";
		System.out.println("Dog name :" + d1.color);
		System.out.println("Dog color :" + d1.name);
		d1.eat();
		d1.sound();

		d1 = new Dog();

		final Dog d2 = new Dog();

		// final variables can be initialized only once
//		d2 = new Dog();

	}

}
