package corejava.oops.innerClass.nonStatic_innerClass.practice.a2;

public class MainClass {
	public static void main(String[] args) {
		Outer o = new Outer();
		o.mobileName = "Redmi";
		System.out.println(o.mobileName);
		o.mobile();

		Outer.Inner i = o.new Inner();
		i.laptopName = "Asus";
		System.out.println(i.laptopName);
		i.laptop();

	}

}
