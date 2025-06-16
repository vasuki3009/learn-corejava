package corejava.oops.exception.throwsKeyword.examples.a1;

public class Remo {
	// static block // it belongs to class
	static {
		System.out.println("I am in static");
	}

	// non static block // instance block // when object is created it runs
	{
		System.out.println("I am in non static (instance)");
	}

}
