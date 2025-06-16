package corejava.basics.ch_08_string.examples.a1;

public class StringMethodsExample {
	public static void main(String[] args) {

		String text;

		// toUpperCase()
		// converts a string to upper case letters
		// returns a string converted to uppercase
		text = "java".toUpperCase();
		System.out.println(text); // JAVA

		// toLowerCase()
		// converts a string to lower case letters
		// returns a string converted to lowercase
		text = "JAVA".toLowerCase();
		System.out.println(text); // java

		boolean flag;
		// contains("value")
		// check whether a string contains a sequence of characters
		// returns true if the string contains "value" otherwise false
		flag = "i love india".contains("india");
		System.out.println(flag); // true

		flag = "i love india".contains("japan");
		System.out.println(flag); // false

		// equals("string")
		// compare two strings
		// returns true if the strings are equal, otherwise false
		flag = "india".equals("india");
		System.out.println(flag); // true

		flag = "india".equals("INDIA");
		System.out.println(flag); // false

		// equalsIgnoreCase()
		// compares two strings, ignoring case considerations
		// returns true if the strings are equal, and false if not
		flag = "indonesia".equalsIgnoreCase("INDONESIA");
		System.out.println(flag); // true

		// replaceAll("oldText", "newText")
		// replaces each substring of this string that matches the given
		// regular expression with the given replacement
		text = "Hello World".replaceAll("World", "People");
		System.out.println(text);

		int index;
		// indexOf('character')
		// returns the index or position of the first found occurrence of
		// the specified characters in a string
		// returns -1 if the character is not found
		index = "java".indexOf('j');
		System.out.println(index); // 0

		index = "java".indexOf('J');
		System.out.println(index); // -1

		char character;
		// charAt(index)
		// returns the character values at the specified index or position
		character = "java".charAt(0);
		System.out.println(character); // j

		int size;
		// length()
		// returns the length of a specified string
		// returns the total count of characters in the specified string
		size = "java".length();
		System.out.println(size); // 4

		// isEmpty()
		// checks whether a string is empty or not
		// returns true if the length is 0 otherwise false
		flag = " ".isEmpty();
		System.out.println(flag); // false

		flag = "".isEmpty();
		System.out.println(flag); // true

		// isBlank()
		// returns true if the string is blank
		// or contains only white space otherwise, false
		flag = "      ".isBlank();
		System.out.println(flag); // true

		// lastIndexOf('character')
		// returns the position or index of last found occurrence of
		// specified characters in a string
		// return -1 if the character is not found
		index = "java".lastIndexOf('a');
		System.out.println(index); // 3

		// endsWIth("text")
		// tests if this string ends with specified suffix
		// checks whether a string ends with the specified character(s)
		// returns true or false
		flag = "sun shine".endsWith("shine");
		System.out.println(flag); // true

		// startsWith("text")
		// checks whether a string starts with specified character(s)
		// returns true or false
		flag = "hello world".startsWith("hello");
		System.out.println(flag); // true

		// trim()
		// removes whitespace from both ends of a string
		// returns the resulting string
		text = "         sun shine            ".trim();
		System.out.println(text);
	}

}
