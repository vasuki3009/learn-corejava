package corejava.generics.genericClass.example.a2;

public class GenericPrinter<T> {

	private T x;

	public GenericPrinter(T x) {
		this.x = x;
	}

	public void print() {
		System.out.println(this.x);
	}

}
