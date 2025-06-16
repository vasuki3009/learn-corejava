package corejava.oops.innerClass.nonStatic_innerClass.example.a2;

public class Outer {
	public int outerNum;

	public void mobile() {
		System.out.println("I'm using mobile");
	}

	public class Inner {
		public int innerNum;

		public void laptop() {
			System.out.println("I'm using laptop");
		}
	}

}
