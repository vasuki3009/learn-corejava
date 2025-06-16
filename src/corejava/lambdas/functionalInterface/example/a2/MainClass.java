package corejava.lambdas.functionalInterface.example.a2;

public class MainClass {

	public static void main(String[] args) {
		// normal code
		Animal cat = new Animal() {
			@Override
			public void sound(String p) {
				System.out.println(p + " Meow meow.");
			}
		};
		cat.sound("#");

		// code using lambdas
		Animal dog = (p) -> {
			System.out.println(p + " Bow bow.");
		};
		dog.sound("$");

		// code using lambdas further improved
		Animal cow = p -> System.out.println(p + " Ambhaah.");
		cow.sound("@");
	}

}