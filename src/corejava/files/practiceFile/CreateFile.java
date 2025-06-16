package corejava.files.practiceFile;

import java.io.File;

public class CreateFile {

	public static void main(String[] args) {
		String path = "D:\\files\\saranya.txt";
		File f = null;
		try {
			f = new File(path);
			f.createNewFile();
			System.out.println("File is created" + path);

		} catch (Exception e) {
			System.out.println("Something went wrong");
			e.printStackTrace();
		}

	}

}
