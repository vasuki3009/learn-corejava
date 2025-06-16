package corejava.basics.ch_03_variable.examples.a1;

public class VariableExample5 {

	public static void main(String[] args) {
		int a, b, c;
		a = 1;
		b = 2;
		c = 3;

		int d = 4, e = 5, f = 6;
		int g = a;
		int h, i = 7;
//		System.out.println(h); // throw error
		h = 8;
		System.out.println(a + b + c + d + e + f + g + h + i);
	}

}
