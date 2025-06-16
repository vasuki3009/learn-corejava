package corejava.oops.exception.trycatch.examples.a1;

public class TryCatchExample4 {

	public static void main(String[] args) {
		int[] a = { 1, 2, 3, 4, 5 };
		int size = a.length;

		try {
			System.out.println(a[-1]);
		} catch (ArrayIndexOutOfBoundsException e) {
			System.err.println("ARRAY_INDEX_SHOULD_BE_ZERO_OR_LESS_THAN_" + size);
			e.printStackTrace();
		}

		System.out.println("PROGRAM_FINISHED");
	}

}
