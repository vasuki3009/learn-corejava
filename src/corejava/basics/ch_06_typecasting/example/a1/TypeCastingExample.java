package corejava.basics.ch_06_typecasting.example.a1;

public class TypeCastingExample {

	public static void main(String[] args) {
		int i = 10;
		System.out.println(i);
		int u = (int) 30.7;
		System.out.println(u);
		double a = 1.12345678912345;
		float b = (float) a;
		System.out.println(b);

		long c = (long) a;
		System.err.println(c);
		
		char d=(char)a;
		System.out.println(d);
		
		byte e=(byte)a;
		System.out.println(e);
		long l=123456789012345l;
		int lee=(int)l;
		System.out.println(lee);
		
	}

}