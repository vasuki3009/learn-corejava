package corejava.oops.innerClass.static_innerClass.example.a1;

// Static inner class

public class OuterClass {

	public int number = 6;

	public void heyThere() {
		System.out.println("Hey there!");
	}

	public static class InnerClass {
		public int innerNumber = 10;

		public void whatsUp() {
			System.out.println("What's up from the Inner Class");
		}
	}

}
