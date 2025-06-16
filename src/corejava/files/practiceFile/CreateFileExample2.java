package corejava.files.practiceFile;

import java.io.File;

public class CreateFileExample2 {

	public static void main(String[] args) {
		String file = "D:\\CrreateFile\\Saranya.txt";
		File c = null;

		try {
			c = new File(file);
			if (c.createNewFile()) {
				System.out.println("File created");
			} else {
				System.out.println("File already exist");
			}
		} catch (Exception e) {
			System.out.println("File cant create");
			e.printStackTrace();
		}

	}

}
