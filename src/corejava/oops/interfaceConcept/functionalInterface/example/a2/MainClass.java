package corejava.oops.interfaceConcept.functionalInterface.example.a2;

public class MainClass {

	public static void main(String[] args) {
		Restaurant r;
		r = new Restaurant() {

			@Override
			public void foodDeliver() {
				System.out.println("Your order is accepted");

			}
		};
		r.foodDeliver();

		Restaurant t;
		t = new Restaurant() {

			@Override
			public void foodDeliver() {
				System.out.println("your order is declined");
			}

		};
		t.foodDeliver();

	}

}
