package corejava.singleton.lazy.practice.a2;

public class MainClass {
	public static void main(String[] args) {
		Transport t = Transport.getInstance();
		System.out.println(t);
	}

}
