package corejava.lambdas.functionalInterface.practice.withDoubleParameter;

public class MainClass {
	public static void main(String[] args) {
		Car x = new Car() {

			@Override
			public void carName(String a, String b) {
				System.out.println(a + "BMW" + b);

			}
		};
		x.carName("#", "&");

		Car y = (a, b) -> {
			System.out.println(a + "Tesla" + b);
		};
		y.carName("#", "%");

		Car z = (a, b) -> System.out.println(a + "Mahendira" + b);
		z.carName("$", "*");

	}

}
