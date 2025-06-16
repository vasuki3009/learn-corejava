package corejava.files.practiceFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class CopyFileWithoutMethod {
	public static void main(String[] args) throws IOException {
		String Sourcefile = "D:\\CreateFile\\Saranya.txt";
		String Targetfile = "D:\\CreateFile\\Saranya-new.txt";
		File Sfile = new File(Sourcefile);
		File Tfile = new File(Targetfile);
		FileInputStream fileI = new FileInputStream(Sfile);
		FileOutputStream fileO = new FileOutputStream(Tfile);

		try {
			int data;
			while ((data = fileI.read()) != -1) {
				fileO.write(data);
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			fileI.close();
			fileO.close();

		}

	}

}
