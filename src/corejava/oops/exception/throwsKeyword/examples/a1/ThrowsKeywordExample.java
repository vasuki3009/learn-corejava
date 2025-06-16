package corejava.oops.exception.throwsKeyword.examples.a1;

public class ThrowsKeywordExample {

	public static void main(String[] args) throws ClassNotFoundException { // or Exception
		// both static block and instance block will be executed
		// Remo r = new Remo();

		// Qualified class name * : packagename.classsname
		Class.forName("corejava.oops.staticKeyword.block.examples.a1.Remo");// only static will run

	}

}

//checked exception     compiletime

//unchecked exception   runtime