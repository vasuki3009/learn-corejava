package corejava.oops.innerClass.static_innerClass.example.a1;

// Creating a object of static inner class

public class MainClass {

	public static void main(String[] args) {
		OuterClass outer = new OuterClass();
		System.out.println(outer.number);
		outer.heyThere();

		// InnerClass inner = new InnerClass();

		OuterClass.InnerClass inner = new OuterClass.InnerClass();
		System.out.println(inner.innerNumber);
		inner.whatsUp();

	}

}
