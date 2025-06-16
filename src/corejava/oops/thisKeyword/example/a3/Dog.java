package corejava.oops.thisKeyword.example.a3;

public class Dog {
	private String name;
	private int age;

	public Dog(String name, int age) {
		// not allowed to do anything else before constructor call using this keyword
//		System.out.println("Hi Mom!");
		this(name);
		this.age = age;
	}

	public Dog(String name) {
		this.name = name;
	}
	
	// NO ARGS CONSTRUCTOR
	public Dog() {
		this("NO_NAME", 0);
	}

	
	
//	public void setName(String name) {
//		this.name = name;
//	}

	public String getName() {
		return name;
	}

//	public void setAge(int age) {
//		this.age = age;
//	}

	public int getAge() {
		return age;
	}

	public void printThis() {
		System.out.println(this);
	}

//	this keyword is not allowed in static method
//	public static void something(String name) {
//		this.name = name;
//	}
}
