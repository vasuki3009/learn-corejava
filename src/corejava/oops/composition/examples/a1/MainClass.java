package corejava.oops.composition.examples.a1;

public class MainClass {

	public static void main(String[] args) {
		City c1 = new City();
		c1.name = "Hosur";

		Address a1 = new Address();
		a1.line1 = "Amman Nagar";
		a1.line2 = "Dinnur";

		Person p1 = new Person();
		p1.name = "Vasuki";
		p1.address = a1;
		p1.city = c1;

		System.out.println(p1.name);
		System.out.println(p1.address);
		System.out.println(p1.city);

		System.out.println();

		System.out.println(p1);

	}

}
