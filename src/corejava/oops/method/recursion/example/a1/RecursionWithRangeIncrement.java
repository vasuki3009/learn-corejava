package corejava.oops.method.recursion.example.a1;

public class RecursionWithRangeIncrement {

	public static void main(String[] args) {
		int z = add(1, 5);
		System.out.println(z);

	}

	public static int add(int start, int end) {
		int res = 0;

		if (start < end) {
			res = start + add(start + 1, end);
		} else {
			return start;
		}

		return res;
	}

}
