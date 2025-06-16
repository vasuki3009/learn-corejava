package corejava.reflection.field.example.a1;

import java.lang.reflect.Field;

public class MainClass {

	public static void main(String[] args) throws Exception {
		Dog d1 = new Dog("Stella", 2);
		// d1.name = "Boss"; // private access not allowed
		// System.out.println(d1.name); // private access not alloowed
		// System.out.println(d1.age); // private access not allowed

		// getClass()
		// this method call is our window into a ton of reflection capabilities in java
		Field[] dogFields = d1.getClass().getDeclaredFields();

		for (Field field : dogFields) {
			System.out.println(field.getName());
		}

		for (Field field : dogFields) {
			if (field.getName().equals("name")) {

				// to make the private final field accessible
				field.setAccessible(true);

				// throws IllegalAccessException
				field.set(d1, "Mikey");
			}
		}
		System.out.println(d1.getName());

	}

}
