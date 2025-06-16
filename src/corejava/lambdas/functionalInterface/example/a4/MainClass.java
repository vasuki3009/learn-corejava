package corejava.lambdas.functionalInterface.example.a4;

public class MainClass {

	public static void main(String[] args) {
		// normal code
		MathOperation a1 = new MathOperation() {
			@Override
			public int operation(int a, int b) {
				// int result = a + b;
				// return result;
				return a + b;
			}

		};

		int r1 = a1.operation(2, 2);
		System.out.println("addition 1 : " + r1);

		// using lambda expression
		MathOperation a2 = (a, b) -> {
			return a + b;
		};
		int r2 = a2.operation(4, 4);
		System.out.println("addition 2 : " + r2);

		// using lambda expression
		MathOperation s1 = (a, b) -> a - b;
		int r3 = s1.operation(10, 5);
		System.out.println("subtraction : " + r3);
	}
}
