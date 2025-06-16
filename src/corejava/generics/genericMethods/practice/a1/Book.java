package corejava.generics.genericMethods.practice.a1;

public class Book {
	public static void main(String[] args) {
		BookDetails("Alice's Adventures in Wonderland", 501);
		BookDetails("To Kill a Mockingbird", 900);

	}

	public static <T, U> void BookDetails(T name, U rate) {
		System.out.println("Book name" + name);
		System.out.println("Book rate" + rate);

	}

}
