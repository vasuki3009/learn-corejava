package corejava.oops.method.recursion.example.a1;

public class RecursionWithRangeDecrement {

	public static void main(String[] args) {

		int z = sum(2, 5);
		System.out.println(z);

	}

	public static int sum(int start, int end) {
		int res = 0;
		if (end > start) {
			res = end + sum(start, end -1);
		} else {
			return end;
		}
		return res;
	}


}
