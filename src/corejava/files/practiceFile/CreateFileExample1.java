package corejava.files.practiceFile;

import java.io.File;

public class CreateFileExample1 {

	public static void main(String[] args) {
		String file = "D:\\CrreateFile\\vaishu.txt";
		File f = null;

		try {
			f = new File(file);
			if (f.exists()) {
				System.out.print("File already exists");
			} else if (f.createNewFile()) {
				System.out.println("New File created");
			} else {
				System.out.println("File cant created");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
