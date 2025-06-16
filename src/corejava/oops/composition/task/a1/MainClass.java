package corejava.oops.composition.task.a1;

public class MainClass {
	// Create POJO class Author
	// Define 2 instance variables
	// 1. name of type String
	// 2. email of type String
	// Create POJO class Publisher
	// Define 2 instance variables
	// 1. name of type String
	// 2. city of type String
	// Create POJO class Book
	// Define 3 instance variables
	// 1. name of type String
	// 2. author of type Author
	// 3. publisher of type Publisher
	// Demonstrate with the help of 1 object in Main Class
	public static void main(String[] args) {
		Author a = new Author();
		a.name = "Tagore";
		a.email = "vaishu@gamil.com";

		Publisher p = new Publisher();
		p.city = "Hosur";
		p.name = "Penguin randrom";

		Book b = new Book();
		b.name = "Java";
		b.author = a;
		b.publisher = p;
		System.out.println(b.name);
		System.out.println(b.author);
		System.out.println(b.publisher);

	}

}
