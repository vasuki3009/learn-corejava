package corejava.files.examples.a1;

import java.io.FileReader;
import java.io.IOException;

// FileReader class

public class ReadFromFile {

	// read()
	// returns the character read, or -1 if the end of the stream has been reached

	public static void main(String[] args) throws IOException {
		String filePath = "D:\\CreateFile\\Saranya.txt";
		FileReader fr = null;
		try {
			fr = new FileReader(filePath);
			int i;
			while ((i = fr.read()) != -1) {
				System.out.print((char) i);
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			fr.close();
		}
	}

} // end class