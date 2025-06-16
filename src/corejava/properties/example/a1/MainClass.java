package corejava.properties.example.a1;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class MainClass {

	public static void main(String[] args) throws IOException {
		String projectPath = System.getProperty("user.dir");
		System.out.println(projectPath);
		String filePath = projectPath + "\\src\\corejava\\properties\\example\\a1\\vasuki.properties";
		System.out.println(filePath);

		FileInputStream fis = null;
		Properties p = new Properties();
		String name = "";
		String city = "";

		try {
			fis = new FileInputStream(filePath);
			p.load(fis);
			name = p.getProperty("name");
			city = p.getProperty("city");

		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			fis.close();
		}

		System.out.println("Name: " + name);
		System.out.println("City: " + city);

	}

}
