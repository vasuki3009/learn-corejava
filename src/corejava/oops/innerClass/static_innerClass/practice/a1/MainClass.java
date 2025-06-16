package corejava.oops.innerClass.static_innerClass.practice.a1;

public class MainClass {

	public static void main(String[] args) {
		Outer o = new Outer();

		Outer.Inner i = new Outer.Inner();
		System.out.println(i.y);
		i.circle();

	}

}
