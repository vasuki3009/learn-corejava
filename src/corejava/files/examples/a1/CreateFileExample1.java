package corejava.files.examples.a1;

import java.io.File;

public class CreateFileExample1 {

	public static void main(String[] args) {
		String filePath = "D:\\selenium-files\\python.txt";
		File file = null;

		try {
			file = new File(filePath);
			file.createNewFile();
			System.out.println("FILE_CREATED_AT: " + filePath);
		} catch (Exception e) {
			System.err.println("SOMETHING_WENT_WRONG");
			e.printStackTrace();
		}
	}

}
