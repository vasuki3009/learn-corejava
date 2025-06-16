package corejava.oops.constructor.copyConstructor.example.a1;

public class MainClass {

	public static void main(String[] args) {
		Song s1 = new Song("Yuvan", "Mersal");
		System.out.println(s1.artist + ", " + s1.movie);
		System.out.println(s1); // Song@251a69d7

		Song s2 = s1; // shallow copy
		System.out.println(s2); // Song@251a69d7

		Song s3 = new Song(s1); // deep copy
		System.out.println(s3); // Song@7344699f

	}

}
