package corejava.oops.innerClass.methodLocal_innerClass.example.a1;

// Method Local Inner Class

public class OuterClass {

	public int number = 6;

	public void heyThere() {
		System.out.println("Hey there!");

		class LocalInnerClass {
			public String localInnerClassText = "Here's Remo";

			public void printLocalInnerClassText() {
				System.out.println(localInnerClassText);
			}
		}

		LocalInnerClass lic = new LocalInnerClass();
		lic.printLocalInnerClassText();
	}
}
