package corejava.oops.method.recursion.practice;

public class RecursionWithRange {

	public static void main(String[] args) {
		int z = add(1 , 5);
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
