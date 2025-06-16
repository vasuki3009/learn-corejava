package corejava.singleton.eager.practice.example.a1;

public class MainClass {
	public static void main(String[] args) {
		Transport t = Transport.getInstance();
		System.out.println(t);
	}

}
