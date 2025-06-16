package corejava.oops.method.returntype.exmple.a1;

public class MethodWithReturnTypeExample {

	public static void main(String[] args) {
		String x = printName();
		System.out.println(x);

		int n = printNumber();
		System.out.println(n);

		byte b = printByte();
		System.out.println(b);

		short s = printShort();
		System.out.println(s);

		long l = printLong();
		System.out.println(l);

		char c = printChar();
		System.out.println(c);

		boolean B = printBoolean();
		System.out.println(B);

		float f = printFloat();
		System.out.println(f);

		double d = printDouble();
		System.out.println(d);

	}

	public static String printName() {
		String name = "vasuki";
		return name;
	}

	public static int printNumber() {
		int num = 2;
		return num;
	}

	public static byte printByte() {
		byte byteB = 2;
		return byteB;
	}

	public static short printShort() {
		short shortS = 9;
		return shortS;
	}

	public static long printLong() {
		long longL = 290;
		return longL;
	}

	public static char printChar() {
		char character = 'v';
		return character;
	}

	public static boolean printBoolean() {
		boolean booleanB = true;
		return booleanB;
	}

	public static float printFloat() {
		float floatF = 3.5f;
		return floatF;
	}

	public static double printDouble() {
		double doubleD = 2.344;
		return doubleD;
	}

}
