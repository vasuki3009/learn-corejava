package corejava.record.practice.a1;

public class MainClassCar {

	public static void main(String[] args) {
		CarClass c1 = new CarClass("BMW", "Blue");
		System.out.println(c1);
		System.out.println(c1.getCarname());
		System.out.println(c1.getCarcolor());
		System.out.println(c1.hashCode());

		System.out.println();

		CarRecord c2 = new CarRecord("Tesla", "Black");
		System.out.println(c2);
		System.out.println(c2.carname());
		System.out.println(c2.carcolor());
		System.out.println(c2.hashCode());

	}

}
