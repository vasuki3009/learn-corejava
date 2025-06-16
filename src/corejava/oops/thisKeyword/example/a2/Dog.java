package corejava.oops.thisKeyword.example.a2;

public class Dog {
	private String name;
	private int age;
	
	public Dog(String name , int age) {
		this.name = name;
		this.age = age;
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
