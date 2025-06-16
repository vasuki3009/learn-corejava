package corejava.basics.ch_11_loops.forLoop.examples.a2;

public class ForLoopUsingIntegerArrayDecrement {

	public static void main(String[] args) {
		int[] a = { 10, 20, 30, 40, 50 };
		int size = a.length;
		for (int index = size - 1; index >=0; index--) {
			System.out.println(a[index]);
		}

	}

}
