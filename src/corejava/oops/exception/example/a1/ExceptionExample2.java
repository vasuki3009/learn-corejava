package corejava.oops.exception.example.a1;

public class ExceptionExample2 {

	public static void main(String[] args) {
		String name = null;

		// code without exception handling
		
		if (name.equals("abc")) {
			System.out.println("name is equal to abc");
		} else {
			System.out.println("name is not equal to abc");
		}

		System.out.println("PROGRAM_FINISHED");
	}

}
