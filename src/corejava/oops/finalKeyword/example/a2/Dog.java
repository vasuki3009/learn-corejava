package corejava.oops.finalKeyword.example.a2;

public class Dog extends Animal{

	@Override
	public void sound() {
		System.out.println("Bow Bow");
	}
	
	//cannot override final method eat() from animal class
//	@Override
//	public void eat() {
//		
//	}
	
}
