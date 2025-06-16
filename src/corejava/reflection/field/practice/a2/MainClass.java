package corejava.reflection.field.practice.a2;

import java.lang.reflect.Field;

public class MainClass {

	public static void main(String[] args) throws Exception {
		Cat c = new Cat("Mikki", 4);
		System.out.println(c.getName());
		System.out.println(c.getAge());

		Field[] fields = c.getClass().getDeclaredFields();

		for (Field f : fields) {
			System.out.println(f.getName());

		}

		for (Field f : fields) {
			if (f.getName().equals("name")) {
				f.setAccessible(true);
				f.set(c, "March");
			}

		}
		System.out.println(c.getName());

	}

}
