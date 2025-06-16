package corejava.lambdas.functionalInterface.practice.withParameter;

public class MainMethod {
	public static void main(String[] args) {
		Car x = new Car() {

			@Override
			public void carName(String a) {
				System.out.println(a + " BMW");

			}

		};
		x.carName("%");

		Car y = a -> {
			System.out.println(a + "Tesla");
		};
		y.carName("#");

		Car z = a -> System.out.println(a + "Mahendira");
		z.carName("$");

	}

}
