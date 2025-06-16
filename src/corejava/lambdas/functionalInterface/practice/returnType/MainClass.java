package corejava.lambdas.functionalInterface.practice.returnType;

public class MainClass {
	public static void main(String[] args) {
		Car x = new Car() {

			@Override
			public String carName(String a) {
				return a;
			}

		};
		String name1 = x.carName("BMW");
		System.out.println(name1);

		Car y = a -> {
			return a;
		};
		String name2 = y.carName("Tesla");
		System.out.println(name2);

		Car z = a -> a;
		String name3 = z.carName("BMW");
		System.out.println(name3);
	}

}
