package corejava.oops.innerClass.methodLocal_innerClass.practice.a2;

public class Outer {
	public String mobileName;

	public void mobile() {
		System.out.println(" mobile");

		class LocalInnerClass {
			public static String name;

			public void laptop() {
				System.out.println("Laptop");
			}
		}
		LocalInnerClass l = new LocalInnerClass();
		l.laptop();
		l.name = "vasuki";
		System.out.println(l.name);
	}

}
