package corejava.reflection.method.example.a2;

public class Food {

	private final String name;
	private int rate;

	public Food(String name, int rate) {
		super();
		this.name = name;
		this.rate = rate;
	}

	public String getName() {
		return name;
	}

	public int getRate() {
		return rate;
	}

	public void printWithoutStatic(int n) {
		System.out.println("Public Non-static" + n);
	}

	public static void printWithStatic() {
		System.out.println("Public static");
	}

	private void withoutStatic() {
		System.out.println("Private Non-static");
	}

	private static void withStatic() {
		System.out.println("Private static");
	}

}
