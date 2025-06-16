package corejava.oops.innerClass.nonStatic_innerClass.practice.a1;

public class MainClass {

	public static void main(String[] args) {
		Outer o = new Outer();

		Outer.Inner i = o.new Inner();
		System.out.println(i.y);
		i.circle();

	}

}
