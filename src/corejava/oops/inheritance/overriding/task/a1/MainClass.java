package corejava.oops.inheritance.overriding.task.a1;

public class MainClass {
	// create a class called Restaurant{}
	// create a method called makeDish()
	// create a class called BiryaniChef{}
	// create a class called PalakPaneerChef{}
	// override method makeDish from Restaurant class
	// in classes namely BiryaniChef & PalakPaneerChef
	// show the implementation in Main class with 3 objects

	public static void main(String[] args) {
		Restaurant r = new Restaurant();
		r.makeDish();

		BiryaniChef b = new BiryaniChef();
		b.makeDish();

		PalakPaneerChef p = new PalakPaneerChef();
		p.makeDish();

	}

}
