package corejava.singleton.lazy.practice.a1;

public class Food {

	public static Food f;

	private Food() {
		System.out.println("Constructor is working");
	}

	public static Food getInstance() {
		if (f == null) {
			f = new Food();
			return f;
		} else {
			return f;
		}
	}

}
