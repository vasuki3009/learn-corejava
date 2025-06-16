package corejava.oops.finalKeyword.example.a2;

public class MainClass {

	public static void main(String[] args) {
		Dog d = new Dog();
		d.color = "Brown";
		d.name = "Marsh";

		System.out.println("Dog name :" + d.color);
		System.out.println("Dog color :" + d.name);
		d.eat();
		d.sound();

	}

}
