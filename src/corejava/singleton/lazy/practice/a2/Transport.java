package corejava.singleton.lazy.practice.a2;

public class Transport {

	public static Transport t;

	private Transport() {
		System.out.println("Transport");
	}

	public static Transport getInstance() {

		if (t == null) {
			t = new Transport();
			return t;
		} else {
			return t;

		}
	}

}
