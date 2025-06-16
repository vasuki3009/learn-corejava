
package corejava.properties.practice.a1;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class MainClass {
	public static void main(String[] args) throws IOException {
		String filepath = System.getProperty("user.dir");
		System.out.println(filepath);
		String file = filepath + "\\src\\corejava\\properties\\practice\\a1\\hoteldetail.properties";
		System.out.println(file);

		FileInputStream fis = null;
		Properties p = new Properties();
		String food = "";
		String hotel = "";

		try {
			fis = new FileInputStream(file);
			p.load(fis);
			food = p.getProperty("food");
			hotel = p.getProperty("hotel");

		} catch (Exception e) {
			e.printStackTrace();

		} finally {
			fis.close();
		}
		System.out.println(food);
		System.out.println(hotel);
	}

}
