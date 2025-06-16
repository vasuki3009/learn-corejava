package corejava.files.examples.a1;

import java.io.File;

public class DeleteFileExample1 {

	public static void main(String[] args) {
		String filePath = "D:\\selenium-files\\python.pdf";
		File file;
		try {
			file = new File(filePath);

			// checking whether file is present or not
			if (file.exists()) {
				// delete file
				file.delete();
				System.out.println("FILE_DELETED_AT: " + filePath);
			} else {
				// file not found
				System.out.println("FILE_NOT_FOUND_AT: " + filePath);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
