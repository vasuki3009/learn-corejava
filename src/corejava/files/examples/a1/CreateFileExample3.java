package corejava.files.examples.a1;

import java.io.File;

public class CreateFileExample3 {

	public static void main(String[] args) {
		String filePath = "D:\\Documents\\python.pdf";
		File file;

		try {
			file = new File(filePath);
			if (file.createNewFile()) {
				System.out.println("FILE_CREATED_AT: " + filePath);
			} else {
				System.out.println("FILE_ALREADY_EXISTS_AT: " + filePath);
			}
		} catch (Exception e) {
			System.err.println("SOMETHING_WENT_WRONG");
			e.printStackTrace();
		}
	}
}
