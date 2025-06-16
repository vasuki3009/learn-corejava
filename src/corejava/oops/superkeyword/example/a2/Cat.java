package corejava.oops.superkeyword.example.a2;

public class Cat extends Animal {
	public String catFoodPreference;

	public Cat(int age, String name, String catFoodPreference) {
//		System.out.println("Hi Mom!");
		// super call must be the first statement
		super(age, name);
		this.catFoodPreference = catFoodPreference;
	}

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
//cannot use super keyword in static context
//	public static void attack() {
//		super.makeNoise();
//	}
	
	
	public void jump() {
		System.out.println("Cat" + super.name + " is jumping over the wall");
	}

}
