package corejava.oops.method.recursion.practice;

public class Recursion {

	// 10 + 9 + 8 + 7 + 6 + 5 + 4 + 3 + 2 + 1 + 0 = 55
	public static void main(String[] args) {
//		int y = sum(10);
//		System.out.println(y);

		int y = add(0);
		System.out.println(y);
	}

//	public static int sum(int x) {
//		int result = 0;
//
//		if (x > 0) {
//			result = x + sum(x - 1);
//		} else {
//			return x;
//		}
//		return result;
//
//	}

	public static int add(int x) { // 0 // 1 // 2 // 3 // 4 // 5 // 6 // 7 // 8 //9 //10 //11
		int result = 0;

		if (x < 11) { // 0
			result = x + add(x + 1);
			// 0 + add(0 + 1)
			// 3 + add(3 + 1)
			// 1 + add(1 + 1)
			// 4 + add(4 + 1)
			// 5 + add(5 + 1)
			// 2 + add(2 + 1)
			// 6 + add(6 + 1)
			// 7 + add(7 + 1)
			// 8 + add(8 + 1)
			// 9 + add(9 + 1)
			// 10 + add(10 + 1)
			// 55

		} else {
			return x; //11 + 55
		}
		return result;
	}

}
