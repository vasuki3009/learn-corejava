package corejava.oops.interfaceConcept.multiple.example.a1;

public class Zomato implements Mangalam, Rayalseema {

	@Override
	public void deliverFromRayalseema() {
		System.out.println("Your food deliver from Rayalseema");

	}

	@Override
	public void deliverFromMangalam() {
		System.out.println("Your food deliver from Mangalam");

	}

}
