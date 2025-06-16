package corejava.lambdas.functionalInterface.example.a3;

public class MainClass {

	public static void main(String[] args) {
		// normal code
		Animal cat = new Animal() {
			@Override
			public void sound(String p, String s) {
				System.out.println(p + " Meow meow. " + s);
			}
		};
		cat.sound("#", "*");

		// code using lambdas
		Animal dog = (p, s) -> {
			System.out.println(p + " Bow bow. " + s);
		};
		dog.sound("$", "!");

		// code using lambdas further improved
		Animal cow = (p, s) -> System.out.println(p + " Ambhaah. " + s);
		cow.sound("@", "#");
	}

}