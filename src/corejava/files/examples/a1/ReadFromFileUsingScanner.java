package corejava.files.examples.a1;

import java.io.File;
import java.util.Scanner;

public class ReadFromFileUsingScanner {

	public static void main(String[] args) throws Exception {
		String filePath = "D:\\CreateFile\\Saranya.txt";
		String text = "";
		File file = null;
		Scanner scanner = null;
		try {
			file = new File(filePath);
			scanner = new Scanner(file);
			while (scanner.hasNextLine()) {
				text = text + scanner.nextLine() + "\n";
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			scanner.close();
		}
		System.out.println(text);
	}
}
