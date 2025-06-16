package corejava.oops.interfaceConcept.multiple.example.a1;

public class MainClass {

	public static void main(String[] args) {
		Mangalam m;
		Rayalseema r;

		m = new Zomato();
		m.deliverFromMangalam();

		m = new Swiggy();
		m.deliverFromMangalam();

		r = new Swiggy();
		r.deliverFromRayalseema();

		r = new Zomato();
		r.deliverFromRayalseema();

	}

}
