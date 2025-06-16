package corejava.basics.ch_01_introduction;

public class EscapeCharacterExample {

	public static void main(String[] args) {
		// Escape Character Backslash "\"
		// backslash is called as escape character in java
		System.out.println(" \" ");
		System.out.println(" \\ ");
		System.out.println("\\\\");
		System.out.println("\\" + "\\");

		System.out.println(" ' ");

		// we can create a new line using \n inside the string
		System.out.println("We are learning \nJava");
		System.out.println("Hello \rWorld");
	}

}
