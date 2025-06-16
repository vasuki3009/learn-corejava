package corejava.oops.composition.task.a1;

public class Book {
	public String name;
	public Author author;
	public Publisher publisher;

	@Override
	public String toString() {
		return "Book [name=" + name + ", author=" + author + ", publisher=" + publisher + "]";
	}

}
