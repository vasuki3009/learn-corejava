package corejava.singleton.eager.examples.a2;

public class Apple {

	public static Apple x = new Apple();

	private Apple() {
		System.out.println("Apple Constructor is Working");
	}

	public static Apple getInstance() {
		return x;
	}

}
