package corejava.oops.method.overloading.task.a1;

public class MethodOverloadingTask {
	// Create method printData()
	// 1st Parameter : String text
	// 2nd Parameter : int number
	// 3rd Parameter : String data;
	// With these given parameters create as many methods as possible.

	public static void main(String[] args) {
		printData();
		printData("hello", 9, "vasu");
		printData("file", "vasuki", 9);
		printData(6, "Saranya", "word");
		printData("Niru", 3);
		printData(3, "Priya");
		printData("Hello", "Excel");
		printData(9);
		printData("Canva");

	}

	public static void printData() {
		String text = "hrw";
		int number = 9;
		String data = "Java";
		System.out.println(text + " " + number + " " + data);
	}

	public static void printData(String text, int number, String data) {
		System.out.println(text + " " + number + " " + data);
	}

	public static void printData(String data, String txt, int number) {
		System.out.println(data + " " + txt + " " + number);
	}

	public static void printData(int number, String txt, String data) {
		System.out.println(number + " " + txt + " " + data);
	}

	public static void printData(String text, int number) {
		System.out.println(text + " " + number);
	}

	public static void printData(int number, String txt) {
		System.out.println(number + " " + txt);
	}

	public static void printData(String text, String data) {
		System.out.println(text + " " + data);
	}

	public static void printData(int number) {
		System.out.println(number);
	}

	public static void printData(String data) {
		System.out.println(data);
	}

}
