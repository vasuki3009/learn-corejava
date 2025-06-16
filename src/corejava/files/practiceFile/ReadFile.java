package corejava.files.practiceFile;

import java.io.FileReader;
import java.io.IOException;

public class ReadFile {

	public static void main(String[] args) throws IOException {
		String fileread = "D:\\CreateFile\\Saranya.txt";
		FileReader f = null;

		try {
			f = new FileReader(fileread);
			int i;
			while ((i = f.read()) != -1) {
				System.out.print((char) i);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			f.close();
		}

	}

}
