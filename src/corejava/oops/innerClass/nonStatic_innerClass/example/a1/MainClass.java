package corejava.oops.innerClass.nonStatic_innerClass.example.a1;

// Creating object of Non Static Inner Class

public class MainClass {

	public static void main(String[] args) {
		OuterClass outer = new OuterClass();
		System.out.println(outer.number);
		outer.heyThere();

		// InnerClass inner = new InnerClass();
		OuterClass.InnerClass inner = outer.new InnerClass();
		System.out.println(inner.innerNumber);
		inner.whatsUp();

	}

}
