package corejava.files.practiceFile;

import java.io.FileInputStream;
import java.io.IOException;

public class FileInputExample {

	public static void main(String[] args) throws IOException {
		String file = "D:\\CreateFile\\Saranya.txt";
		String t = "";
		FileInputStream f = null;

		try {
			f = new FileInputStream(file);
			int i;
			while ((i = f.read()) != -1) {
				t = t + (char) i;
			}
			System.out.println(t);

		} catch (Exception e) {
			e.printStackTrace();

		}
		finally {
			f.close();
		}

	}

}
