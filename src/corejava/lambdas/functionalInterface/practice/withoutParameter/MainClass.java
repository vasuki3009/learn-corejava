package corejava.lambdas.functionalInterface.practice.withoutParameter;

public class MainClass {

	public static void main(String[] args) {
		Car c = new Car() {
			@Override
			public void carName() {
				System.out.println("BMW");
			}
		};
		c.carName();

		Car a = () -> {
			System.out.println("Tesla");
		};
		a.carName();

		Car b = () -> System.out.println("Thar");
		b.carName();

	}

}
