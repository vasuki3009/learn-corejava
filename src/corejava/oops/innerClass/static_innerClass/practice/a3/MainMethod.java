package corejava.oops.innerClass.static_innerClass.practice.a3;

public class MainMethod {

	public static void main(String[] args) {
		Outer o = new Outer();
		o.name = "vasuki";
		o.student();
		System.out.println(o.name);

		Outer.Inner i = new Outer.Inner();
		i.name = "Charu";
		System.out.println(i.name);
		i.staff();

	}

}
