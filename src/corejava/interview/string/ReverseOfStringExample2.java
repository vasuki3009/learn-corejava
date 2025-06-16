package corejava.interview.string;

public class ReverseOfStringExample2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "e football";
		String res = "";
		int size = str.length();
		for (int i = 0; i < size; i++) {
			res = str.charAt(i) + res;
		}

		System.out.println(res);

	}

}
