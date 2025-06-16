package corejava.singleton.eager.examples.a1;

// Static initializer based Java implementation of
// singleton design pattern

public class Singleton {

//	static member
	private static Singleton instance = new Singleton();

	// private constructor to force the use of

	private Singleton() {
		System.out.println("Singleton is Instantiated.");
	}

	// getInstance() to create Singleton object
	public static Singleton getInstance() {
		return instance;
	}

//	to reference
	public void printSingleton() {
		System.out.println("SINGLETON: " + this);
	}

}
