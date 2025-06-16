package corejava.singleton.lazy.practice.a1;

public class MainClass {

	public static void main(String[] args) {
		Food f1 = Food.getInstance();
		System.out.println(f1);

		Food f2 = Food.getInstance();
		System.out.println(f2);

	}

}
