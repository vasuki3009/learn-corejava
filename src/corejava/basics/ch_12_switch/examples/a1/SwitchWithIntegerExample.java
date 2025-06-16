package corejava.basics.ch_12_switch.examples.a1;

//Write a program based on day of week 
//it should print that name of the day
//1 - MONDAY
//2 - TUESDAY
//3 - WEDNESDAY
//4 - THURSDAY
//5 - FRIDAY
//6 - SATURDAY
//7 - SUNDAY
public class SwitchWithIntegerExample {

	public static void main(String[] args) {
		int day = 6;
		switch (day) {
		case 1:
			System.out.println("Monday");
			break;
		case 2:
			System.out.println("Tuesday");
			break;
		case 3:
			System.out.println("Wednesday");
			break;
		case 4:
			System.out.println("Thursday");
			break;
		case 5:
			System.out.println("Friday");
			break;
		case 6:
			System.out.println("Saturday");
			break;
		case 7:
			System.out.println("Sunday");
			break;
		default:
			System.out.println("Enter values between 1 and 7");
		}

	}

}
