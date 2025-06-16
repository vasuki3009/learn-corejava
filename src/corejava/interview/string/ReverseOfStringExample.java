package corejava.interview.string;

public class ReverseOfStringExample {

	public static void main(String[] args) {
		String x = "Vasuki D."; // .D ikusaV
		String y = "";

		int size = x.length();

		// 0 V // 1 a // 2 s // 3 u // 4 k // 5 i // 6 " " // 7 D // 8 "."
		for (int index = size - 1; index >= 0; index--) {
			y = y + x.charAt(index);
		}

		System.out.println(y);

	}
}
