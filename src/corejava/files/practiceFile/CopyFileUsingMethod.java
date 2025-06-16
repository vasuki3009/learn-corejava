package corejava.files.practiceFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class CopyFileUsingMethod {

	public static void main(String[] args) throws Exception {
		String sourceFilePath = "D:\\Documents\\java.png";
		String targetFilePath = "D:\\Documents\\java-new.png";
		copyFile(sourceFilePath, targetFilePath);
	}

	public static void copyFile(String sourceFilePath, String targetFilePath) throws Exception {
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
