package corejava.oops.innerClass.methodLocal_innerClass.practice.a1;

public class Outer {

	public int x;

	public void square() {
		System.out.println("I am SQUARE");

		class Inner {
			public int y = 50;

			public void circle() {
				System.out.println("I am CIRCLE");
			}
		}

		Inner i = new Inner();
		System.out.println(i.y);
		i.circle();

	}

}
