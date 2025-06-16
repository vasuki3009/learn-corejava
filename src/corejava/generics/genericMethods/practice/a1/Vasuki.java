package corejava.generics.genericMethods.practice.a1;

public class Vasuki {

	public static void main(String[] args) {
		printX("Mersal", "Sam");
		printX("H20", "Nayan");

	}

	public static <A, B> void printX(A a, B b) {
		System.out.println("Name of the Movie :" + a);
		System.out.println("Name of the Actress :" + b);

	}

}
