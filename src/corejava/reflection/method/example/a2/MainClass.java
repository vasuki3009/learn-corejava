package corejava.reflection.method.example.a2;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class MainClass {
	public static void main(String[] args) throws IllegalAccessException, InvocationTargetException {
		Food f = new Food("Parotta", 20);
		f.getName();
		f.getRate();

		Method[] declaredMethods = f.getClass().getDeclaredMethods();

		
		
//		for (Method m : declaredMethods) {
//			System.out.println(m.getName());
//		}
		
//		public non-static - need to use object
		for (Method m : declaredMethods) {
			if (m.getName().equals("printWithoutStatic")) {
				m.invoke(f, 3);
			}
		}

//		public static method - use class 
		for (Method m : declaredMethods) {
			if (m.getName().equals("printWithStatic")) {
				m.invoke(null);
			}
		}
//	private without static
		for (Method m : declaredMethods) {
			if (m.getName().equals("withoutStatic")) {
				m.setAccessible(true);
				m.invoke(f);
			}
		}
//	private static
		for (Method m : declaredMethods) {
			if (m.getName().equals("withStatic")) {
				m.setAccessible(true);
				m.invoke(null);
			}
		}

//		System.out.println(f.ge);

	}

}
