package corejava.generics.genericMethods.example.a1;

public class GenericMethodExample {

	public static void main(String[] args) {
		shout("java");
		shout(50);
		shout(50.55);
		shout('Z');
		shout(true);

		System.out.println();

		scream("java", 50);
		scream(100, 100.50);
		scream(true, "python");
	}

	public static <T> void shout(T t) {
		System.out.println(t + " !!!");
	}

	public static <T, V> void scream(T t, V v) {
		System.out.println(t + " !!!");
		System.out.println(v + " !!!");
	}

}
