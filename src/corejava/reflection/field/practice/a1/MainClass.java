package corejava.reflection.field.practice.a1;

import java.lang.reflect.Field;

public class MainClass {

	public static void main(String[] args) throws Exception {
		Textile t = new Textile("Anuradha", "Salem");
		System.out.println(t.getName());
		System.out.println(t.getCity());

//		reflection
		Field[] fields = t.getClass().getDeclaredFields();

		for (Field f : fields) {
			System.out.println(f.getName());
		}

		for (Field f : fields) {
			if (f.getName().equals("name")) {
				f.setAccessible(true);
				f.set(t, "RVK");

			}

		}

		for (Field f : fields) {
			if (f.getName().equals("city")) {
				f.setAccessible(true);
				f.set(t, "Hosur");
			}

		}

		System.out.println(t.getCity());
		System.out.println(t.getName());

	}

}
