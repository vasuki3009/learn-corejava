package corejava.reflection.method.example.a1;

import java.lang.reflect.Method;

public class MainClass {

	public static void main(String[] args) throws Exception {
		Dog d1 = new Dog("Michael", 2);

		// getClass()
		// Returns the runtime class of this Object.

		// getDeclaredMethods()
		// Returns an array containing Method object
		Method[] dogMethods = d1.getClass().getDeclaredMethods();

		for (Method m : dogMethods) {
			System.out.println(m.getName());
		}

		// for non-static / instance methods with parameters
		for (Method m : dogMethods) {
			if (m.getName().equals("bark")) {
				// throws IllegalAccessException, InvocationTargetException
				m.invoke(d1, 5);
				// myCat.meow(5);
			}
		}

		// for private non-static / instance methods with no parameters
		for (Method m : dogMethods) {
			if (m.getName().equals("heyThisIsPrivateMethod")) {
				m.setAccessible(true);

				// throws IllegalAccessException
				m.invoke(d1);
				// access not allowed for private method
				// myCat.heyThisIsPrivateMethod();
			}
		}

		// for public static methods
		for (Method method : dogMethods) {
			if (method.getName().equals("thisIsPublicStaticMethod")) {

				// throws IllegalAccessException
				method.invoke(null);
				Dog.thisIsPublicStaticMethod();
			}
		}

		// for private static methods
		for (Method method : dogMethods) {
			if (method.getName().equals("thisIsPrivateStaticMethod")) {
				method.setAccessible(true);

				// throws IllegalAccessException
				method.invoke(null);
			}
		}

	}
}