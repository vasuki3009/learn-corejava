package corejava.basics.ch_04_identifier.example.a1;

public class IdentifierExample {

	public static void main(String[] args) {
		// allowed
		String subject = "java";
		String __subject = "python";
		String $$subject = "jjaa";
		int first100number = 102;
		// not allowed
//		int 3num = 4; Cannot start with number
//		int first number = 393; Cannot have space between identifier
//		int #num = 584; Cannot start with special characters except $ and _ 
//		int num@j = 494;
//		int nume@ = 39; Cannot use any other special characters
		
		//Not recommended
		
		int student_roll_num=100;
		
		//best practice
		
		int studentRollNumber=100;
		
	}

}
