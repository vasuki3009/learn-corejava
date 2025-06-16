package hacker_rank.a1;

import java.util.Scanner;

public class MainClass {

	public static void main(String[] args) {
		String input = """
				Hello world
				I am a file
				Read me until end-of-file
								""";
		Scanner sc = new Scanner(input);
		String text = "";
		int line = 0;

		while (sc.hasNext()) {
			line++;
			text = text + line + " " + sc.nextLine() + "\n";
		}
		System.out.print(text);
	}

}
