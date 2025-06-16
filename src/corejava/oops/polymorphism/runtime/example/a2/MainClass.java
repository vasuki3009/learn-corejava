package corejava.oops.polymorphism.runtime.example.a2;

public class MainClass {
	public static void main(String[] args) {
		Shape sh = new Shape();
		Shape c = new Circle();
		Shape s = new Square();

		sh.draw();
		c.draw();
		s.draw();

	}

}
