package corejava.files.practiceFile;

import java.io.File;

public class DeleteFile {

	public static void main(String[] args) {
		String file = "D:\\CrreateFile\\vaishu.txt";
		File f = null;

		try {
			f = new File(file);
			if (f.exists()) {
				f.delete();
				System.out.println("File is deleted " + file);
			} else {
				System.out.println("File not found" + file);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
