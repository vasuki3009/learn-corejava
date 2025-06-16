package corejava.files.practiceFile;

import java.io.FileWriter;
import java.io.IOException;

public class WriteFile {

	public static void main(String[] args) throws IOException {
		String file = "D:\\CreateFile\\Saranya.txt";
		String text = """
				 the original words and form of a written or printed work.
				 (2) : an edited or emended copy of an original work.
				 b. : a work containing such text.
				""";
		FileWriter w = null;

		try {
			w = new FileWriter(file);
			w.write(text);
			System.out.println("FileWrite");
		} catch (Exception e) {
			e.printStackTrace();
		}
		finally {
			w.close();
		}

	}

}
