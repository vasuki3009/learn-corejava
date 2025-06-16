package corejava.oops.method.scope;

public class GlobalScopeExample {

	public static void main(String[] args) {
		System.out.println("Output from main: " + z); // code here can use z

		printZ();
	}

	public static void printZ() {
		System.out.println("Output from printZ: " + z);
	}

	public static int z = 300;

}
