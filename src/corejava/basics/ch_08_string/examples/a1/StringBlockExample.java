package corejava.basics.ch_08_string.examples.a1;

// String Block
// Triple Double Quotes

public class StringBlockExample {

	public static void main(String[] args) {
		String text = "first line \nsecond line \nthird line";
		System.out.println(text);

		String block = """
				Twinkle Twinkle Little Star
				How I Wonder What You Are
				Up Above The World So High
				Like a Diamond in The Sky !!!
				""";
		System.out.println(block);

	}

}
