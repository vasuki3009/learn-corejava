package corejava.singleton.eager.practice.example.a1;

public class Transport {
	public static Transport t = new Transport();

	private Transport() {
		System.out.println("Constructor is working");

	}

	public static Transport getInstance() {
		return t;
	}

}
