package corejava.oops.wrapperClass.example.a1;

public class WrapperClassExample {
	public static void main(String[] args) {
//		String name = "Vasuki";
		String name = new String("Vasuki");

		Byte b1 = new Byte((byte) 1); // this is deprecated // not recommended
		System.out.println("Byte :" + b1);

		Byte b2 = 4;
		System.out.println(b2);

		Short s1 = new Short((short) 75);
		System.out.println("Short :" + s1);

		Short s2 = 34;
		System.out.println(s2);

		Integer n1 = new Integer(10);
		System.out.println(n1);

		Integer n2 = 100;
		System.out.println();

		Long l1 = new Long(345l);
		System.out.println("Long :" + l1);

		Long l2 = 234l;
		System.out.println(l2);

		Float f1 = new Float(2.4f);
		System.out.println("Float :" + f1);

		Float f2 = 4.5f;
		System.out.println(f2);

		Double d1 = new Double(2.345);
		System.out.println("Double :" + d1);

		Double d2 = 3.4567;
		System.out.println(d2);

		Character c1 = new Character('w');
		System.out.println("Character :" + c1);

		Character c2 = 's';
		System.out.println(c2);

		Boolean bo1 = new Boolean(true);
		System.out.println("Boolean :" + bo1);

		Boolean bo2 = true;
		System.out.println(bo2);

	}
}
