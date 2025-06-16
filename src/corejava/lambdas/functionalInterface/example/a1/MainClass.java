package corejava.lambdas.functionalInterface.example.a1;

public class MainClass {

	public static void main(String[] args) {
		// normal code
		Animal cat = new Animal() {
			@Override
			public void sound() {
				System.out.println("Meow meow.");
			}
		};
		cat.sound();

		// code using lambdas
		Animal dog = () -> {
			System.out.println("Bow bow.");
		};
		dog.sound();

		// code using lambdas further improved
		Animal cow = () -> System.out.println("Ambhaah.");
		cow.sound();
	}

}