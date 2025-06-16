package corejava.basics.ch_08_string.examples.a1;

public class StringConcatenationExample {

	public static void main(String[] args) {
		// 1. we can use plus symbol for concatenation
		// Joining String + String => String
		System.out.println("sun" + "shine"); // sunshine
		System.out.println("sun" + " " + "shine");

		String a = "sun";
		String b = "shine";
		System.out.println(a + " " + b); // sun shine

		// Joining String + int => String
		System.out.println("java" + 10); // java10

		// 14 => "14"
		System.out.println(14 + ""); // => "14"
		String x = 14 + "";
		System.out.println(x); // "14"
		System.out.println(x + 5); // "145"
		
		// 2. we can use concat() method for concatenation
		
		String subject = "java";
		String text = "programming";
		
		System.out.println("abc".concat("def"));
		System.out.println("java".concat("programming")); // javaprogramming
		System.out.println("java".concat(" " + "programming")); // java programming
		
		System.out.println(subject.concat(text)); // javaprogramming
		System.out.println(subject.concat(" " + text)); // java programming
		
		// write a code to show output => java : programming
		String course = subject + " : " + text;
		System.out.println(course); // java : programming

	}

}
