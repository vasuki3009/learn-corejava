package corejava.basics.ch_11_loops.forLoop.examples.a2;

public class ForLoopUsingIntegerArrayIncrment {

	public static void main(String[] args) {
		int[] arr = { 10, 20, 30, 40, 50 };
		int size = arr.length;
		for (int index = 0; index < size; index++) {
			System.out.print(arr[index] + ",  ");
		}

	}

}
