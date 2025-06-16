package corejava.oops.staticKeyword.block;

public class MainClass {

	public static void main(String[] args) throws ClassNotFoundException {
		// Both static block and non static block will be executed
//		Remo r = new Remo();

		// only static block will be executed
		// Qualified Class Name === package name.class name
		Class.forName("corejava.oops.staticKeyword.block.Remo");
	}

}
