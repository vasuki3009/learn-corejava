package corejava.files.examples.a1;

import java.io.FileWriter;
import java.io.IOException;

// We can use FileWriter class to create a object of FileWriter
// class and use write() method

public class WriteToFile {

	public static void main(String[] args) throws IOException {
		String filePath = "C:\\files\\python.txt";
		String text = """
				Johny Johny Yes Papa
				Eating Sugar No Papa
				Telling Lies No Papa
				Open your mouth Ha Ha !!!
				""";
		System.out.println(text);
		FileWriter fw = null;
		try {
			fw = new FileWriter(filePath);
			fw.write(text);
			System.out.println("WROTE_TO_FILE_AT: " + filePath);
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("SOMETHING_WENT_WRONG");
		} finally {
			fw.close();
		}
	}

}
