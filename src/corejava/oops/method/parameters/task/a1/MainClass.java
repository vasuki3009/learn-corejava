package corejava.oops.method.parameters.task.a1;

public class MainClass {
	// Create a method with parameter of each primitive data type
	// including string and call them in main method

	public static void main(String[] args) {
		printByte((byte) 2);
		printShort((short) 23);
		printInt(7);
		printLong(345l);
		printFloat(2.4f);
		printDouble(2.5);
		printString("Vasuki");
		printBoolean(true);
		printChar('v');

	}

	public static void printByte(byte byteB) {
		System.out.println(byteB);
	}

	public static void printShort(short shortS) {
		System.out.println(shortS);
	}

	public static void printInt(int intI) {
		System.out.println(intI);
	}

	public static void printLong(long longL) {
		System.out.println(longL);
	}

	public static void printFloat(float floatF) {
		System.out.println(floatF);
	}

	public static void printDouble(double doubleD) {
		System.out.println(doubleD);
	}

	public static void printString(String Strings) {
		System.out.println(Strings);
	}

	public static void printBoolean(boolean booleanB) {
		System.out.println(booleanB);
	}

	public static void printChar(char character) {
		System.out.println(character);
	}

}
