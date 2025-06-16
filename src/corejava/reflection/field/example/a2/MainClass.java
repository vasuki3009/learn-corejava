package corejava.reflection.field.example.a2;

import java.lang.reflect.Field;

public class MainClass {

	public static void main(String[] args) throws Exception {
		Restaurant r1 = new Restaurant("Gani Hotel", "Hosur");

		System.out.println("Restaurant name: " + r1.getName());
		System.out.println("Restaurant city: " + r1.getCity());

//		System.out.println(r.name);
//		System.out.println(r.city)

		// getClass()
		Field[] declaredFields = r1.getClass().getDeclaredFields();

		for (Field f : declaredFields) {
			System.out.println(f.getName());
		}

		for (Field f : declaredFields) {
			if (f.getName().equals("name")) {
				f.setAccessible(true);
				f.set(r1, "Barbeque");
			}
		}

		System.out.println("Restaurant name: " + r1.getName());

	}

}
