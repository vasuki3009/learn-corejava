package corejava.files.practiceFile;

import java.io.File;
import java.util.Scanner;

public class ReadFileScannerExample {
	public static void main(String[] args) {
		String file = "D:\\CreateFile\\Saranya.txt";
		String txt = "";
		File f = null;
		Scanner s = null;

		try {
			f = new File(file);
			s = new Scanner(f);
			while (s.hasNextLine()) {
				txt = txt + s.nextLine() ;
			}
			System.out.println(txt);

		} catch (Exception e) {
			e.printStackTrace();

		} finally {
			s.close();
		}

	}

}
