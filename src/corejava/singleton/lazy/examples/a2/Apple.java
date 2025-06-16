package corejava.singleton.lazy.examples.a2;

public class Apple {

	public static Apple x;

	private Apple() {
		System.out.println("Apple Constructor is Working");
	}

	public static Apple getInstance() {
		if (x == null) {
			x = new Apple();
			return x;
		} else {
			return x;
		}

	}

}
