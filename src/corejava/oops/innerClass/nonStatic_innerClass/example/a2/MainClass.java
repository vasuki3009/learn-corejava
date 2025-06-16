package corejava.oops.innerClass.nonStatic_innerClass.example.a2;

public class MainClass {

	public static void main(String[] args) {
		Outer o = new Outer();
		o.outerNum = 23;
		System.out.println(o.outerNum);
		o.mobile();

		Outer.Inner i = o.new Inner();
		i.innerNum = 45;
		System.out.println(i.innerNum);
		i.laptop();

	}

}
