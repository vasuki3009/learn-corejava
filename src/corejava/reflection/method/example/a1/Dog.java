package corejava.reflection.method.example.a1;

public class Dog {

	private final String name;
	private int age;

	public Dog(String name, int age) {
		this.name = name;
		this.age = age;
	}

	public int getAge() {
		return this.age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getName() {
		return name;
	}

	public void bark(int times) {
		System.out.println("dog is barking " + times + " times !!!");
	}

	private void heyThisIsPrivateMethod() {
		System.out.println("How did you call this???");
	}

	public static void thisIsPublicStaticMethod() {
		System.out.println("I'm public and static");
	}

	private static void thisIsPrivateStaticMethod() {
		System.out.println("I'm private and static");
	}

}
