package hacker_rank.a1;

import java.util.Scanner;

public class BookDetails {
	public String title;
	public String author;
	public int price;

	public void displayBookDetails() {
		System.out.println("Title " + title);
		System.out.println("Author " + author);
		System.out.println("Price " + price);

	}

}

class Solution2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		BookDetails b = new BookDetails();

		System.out.println("Enter a book title");
		b.title = sc.nextLine();

		System.out.println("Enter a book author");
		b.author = sc.nextLine();

		System.out.println("Enter a book price");
		b.price = sc.nextInt();

		b.displayBookDetails();

	}
}
