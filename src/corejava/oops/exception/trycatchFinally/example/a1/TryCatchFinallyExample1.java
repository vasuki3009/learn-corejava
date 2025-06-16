package corejava.oops.exception.trycatchFinally.example.a1;

public class TryCatchFinallyExample1 {

	public static void main(String[] args) {
		int a = 2;
		int b = 0;
		int result = 0;

		// code without exception handling
		try {
			// division
			result = a / b;

		} catch (ArithmeticException e) {
			System.err.println("SOMETHING_WENT_WRONG");
			e.printStackTrace();

		} finally {
			System.out.println("Division: " + result);
		}

		// addition
		result = a + b;
		System.out.println("Addition: " + result);

	}

}
