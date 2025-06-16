package corejava.singleton.eager.examples.a2;

public class MainClass {

	public static void main(String[] args) {
		Apple a1 = Apple.getInstance();
		System.out.println(a1);

		Apple a2 = Apple.getInstance();
		System.out.println(a2);
	}

}
