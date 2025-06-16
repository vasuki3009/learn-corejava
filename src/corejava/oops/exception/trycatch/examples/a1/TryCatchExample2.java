package corejava.oops.exception.trycatch.examples.a1;

public class TryCatchExample2 {

	public static void main(String[] args) {
		String name = null;

		// code with exception handling

		try {
			if (name.equals("abc")) {
				System.out.println("name is equal to abc");
			} else {
				System.out.println("name is not equal to abc");
			}
		} catch (NullPointerException e) {
			System.err.println("SOMETHING_WENT_WRONG");
			e.printStackTrace();
		}

		System.out.println("PROGRAM_FINISHED");
	}

}
