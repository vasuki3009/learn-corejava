package corejava.files.examples.a1;

import java.io.File;

public class CreateFileExample2 {
	public static void main(String[] args) {
		String filePath = "D:\\selenium-files\\python.txt";
		File file = null;

		try {
			file = new File(filePath);

			if (file.exists()) {
				System.out.println("FILE_ALREADY_EXISTS_AT: " + filePath);
			} else if (file.createNewFile()) {
				System.out.println("FILE_CREATED_AT: " + filePath);
			} else {
				System.out.println("FILE_NOT_CREATED");
			}

		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("SOMETHING_WENT_WRONG");
		}
	}
}
