package corejava.singleton.lazy.examples.a1;

// Classical Java implementation of 
// singleton design pattern

public class Singleton {

	private static Singleton instance;

	// private constructor to force the use of
	// getInstance() to create Singleton object
	private Singleton() {
		System.out.println("Singleton is Instantiated.");
	}

	public static Singleton getInstance() {
		if (instance == null)
			instance = new Singleton();
		return instance;
	}

	public void printSingleton() {
		System.out.println("SINGLETON: " + this);
	}

}
