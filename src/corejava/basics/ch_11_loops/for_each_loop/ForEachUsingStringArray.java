package corejava.basics.ch_11_loops.for_each_loop;

public class ForEachUsingStringArray {

	public static void main(String[] args) {
		String[] s = { "abc", "def", "efg" };
		System.out.print("{");
		for (String x : s) {
			System.out.print( x + ", ");
		}
		System.out.print("}");
	}

}
