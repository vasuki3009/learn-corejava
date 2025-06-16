package corejava.oops.innerClass.static_innerClass.practice.a2;

public class MainClass {
	public static void main(String[] args) {
		Outer o = new Outer();
		o.mobileName = "Apple";
		System.out.println(o.mobileName);
		o.mobile();

		Outer.Inner i = new Outer.Inner();
		i.laptopName = "Asus";
		System.out.println(i.laptopName);
		i.laptop();

	}

}
