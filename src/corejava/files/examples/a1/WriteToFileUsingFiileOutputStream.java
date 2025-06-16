package corejava.files.examples.a1;

import java.io.FileOutputStream;
import java.io.IOException;

// FileOutputStream class
// write(byteArray)

public class WriteToFileUsingFiileOutputStream {

	public static void main(String[] args) throws IOException {
		String filePath = "C:\\files\\python.txt";
		String text = "You are the light of his life!";
		FileOutputStream fos = null;
		try {
			fos = new FileOutputStream(filePath);
			byte[] textArray = text.getBytes();
			fos.write(textArray);
			System.out.println("WROTE_TO_FILE_AT: " + filePath);
		} catch (IOException e) {
			e.printStackTrace();
			System.out.println("SOMETHING_WENT_WRONG");
		} finally {
			fos.close();
		}
	}

}
