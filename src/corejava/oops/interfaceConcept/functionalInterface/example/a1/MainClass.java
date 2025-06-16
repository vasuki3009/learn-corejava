package corejava.oops.interfaceConcept.functionalInterface.example.a1;

public class MainClass {

	public static void main(String[] args) {
		Animal dog;
		
		dog = new Animal() {

			@Override
			public void sound() {
				System.out.println("Bow bow");
			}

		};
		dog.sound();
		
		Animal cat;
		cat = new Animal() {

			@Override
			public void sound() {
				System.out.println("Meow Meow");

			}
		};
		
		cat.sound();

	}

}
