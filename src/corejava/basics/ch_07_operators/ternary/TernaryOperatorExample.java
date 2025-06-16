package corejava.basics.ch_07_operators.ternary;

public class TernaryOperatorExample {

	public static void main(String[] args) {
		// Ternary Operator == ?

		System.out.println(true ? "java" : "python"); // java
		System.out.println(false ? "java" : "python"); // python

		System.out.println(true ? 5 : 10); // 5
		System.out.println(false ? 5 : 10); // 10

		String subject;
		subject = true ? "sql" : "machine learning";
		System.out.println(subject); // sql

		subject = false ? "sql" : "machine learning";
		System.out.println(subject); // machine learning

		char character;
		character = true ? 'j' : 'p';
		System.out.println(character); // j

		character = false ? 'j' : 'p';
		System.out.println(character); // p

		byte byteNumber;
		byteNumber = true ? 127 : 0;
		System.out.println(byteNumber); // 127

		byteNumber = false ? 127 : 0;
		System.out.println(byteNumber); // 0

		short shortNumber;
		shortNumber = true ? 32767 : 0;
		System.out.println(shortNumber); // 32767

		shortNumber = false ? 32767 : 0;
		System.out.println(shortNumber); // 0

		int number;
		number = true ? 100 : 10;
		System.out.println(number); // 100

		number = false ? 100 : 10;
		System.out.println(number); // 10

		long longNumber;
		longNumber = true ? 1_234_567_890_123L : 10L;
		System.out.println(longNumber); // 1_234_567_890_123

		longNumber = false ? 1_234_567_890_123L : 10L;
		System.out.println(longNumber); // 10

		float floatNumber;
		floatNumber = true ? 100.50F : 10.50F;
		System.out.println(floatNumber); // 100.50

		floatNumber = false ? 100.50F : 10.50F;
		System.out.println(floatNumber); // 10.50

		double doubleNumber;
		doubleNumber = true ? 100.50 : 10.50;
		System.out.println(doubleNumber); // 100.50

		doubleNumber = false ? 100.50 : 10.50;
		System.out.println(doubleNumber); // 10.50

		boolean flag;
		flag = true ? false : true;
		System.out.println(flag); // false

		flag = false ? false : true;
		System.out.println(flag); // true

	}

}
