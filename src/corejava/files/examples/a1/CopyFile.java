package corejava.files.examples.a1;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class CopyFile {

	public static void main(String[] args) throws Exception {
		String sourceFilePath = "D:\\Documents\\java.png";
		String targetFilePath = "D:\\Documents\\java-new.png";
		File sourceFile = new File(sourceFilePath);
		File targetFile = new File(targetFilePath);
		FileInputStream fis = new FileInputStream(sourceFile);
		FileOutputStream fos = new FileOutputStream(targetFile);
		try {
			int data;
			while ((data = fis.read()) != -1) {
				fos.write(data);
			}
			System.out.println("READ_FILE_FROM: " + sourceFilePath);
			System.out.println("WROTE_FILE_TO: " + targetFilePath);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			fis.close();
			fos.close();
		}
	}

}
