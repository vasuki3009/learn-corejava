package corejava.files.practiceFile;

import java.io.FileOutputStream;
import java.io.IOException;

public class WriteOutputStream {
	public static void main(String[] args) throws IOException {
		String file = "D:\\CreateFile\\Saranya.txt";
		String txt = """
				 the original words and form of a written or printed work.
				""";
		FileOutputStream f = null;

		try {
			f = new FileOutputStream(file);
			f.write(txt.getBytes());
			System.out.println("File Written");
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			f.close();
		}
	}

}
