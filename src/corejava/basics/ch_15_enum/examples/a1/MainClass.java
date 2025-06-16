package corejava.basics.ch_15_enum.examples.a1;

public class MainClass {

	public static void main(String[] args) {
		GenderEnum gender;

		gender = GenderEnum.FEMALE;
		System.out.println(gender);

		gender = GenderEnum.MALE;
		System.out.println(gender);
	}

}
