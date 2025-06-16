package corejava.oops.superkeyword.example.a1;

public class Cat extends Animal {
	public String catFoodPreference;

	@Override
	public void makeNoise() {
		System.out.println("Meow meow");
	}

	public void x() {
		super.makeNoise();

		// super is not required
//		super.eat();
		eat();
		
		// even with super keyword
		// access not allowed for private fields & methods
//		doSomethingPrivate();
	}

}
