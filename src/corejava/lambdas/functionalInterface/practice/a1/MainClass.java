package corejava.lambdas.functionalInterface.practice.a1;

public class MainClass {

	public static void main(String[] args) {
		Employee a1 = new Employee() {

			@Override
			public String getName(String x) {
				return x;
			}

		};
		String n1 = a1.getName("Niru");
		System.out.println(n1);

		Employee a2 = (x) -> {
			return x;
		};
		String n2 = a2.getName("Aaliya");
		System.out.println(n2);

		Employee a3 = x -> x;
		String n3 = a3.getName("Priya");
		System.out.println(n3);

	}

}
