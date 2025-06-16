package corejava.oops.exception.trycatch.examples.a1;

public class TryCatchExample1 {

	public static void main(String[] args) {
		int a = 2;
		int b = 0;
		int result = 0;

		// code with exception handling

		try {
			// division
			result = a / b;
			System.out.println("Division: " + result);
		}
//		catch(ArithmeticException e) {}
		catch (Exception e) {
			System.err.println("Something went wrong");
//			System.err.println(e);
			e.printStackTrace();
		}

		// addition
		result = a + b;
		System.out.println("Addition: " + result);

	}

}
