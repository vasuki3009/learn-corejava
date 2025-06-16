package corejava.oops.method.task.a2;

public class Box {
	public double width;
	public double height;
	public double depth;

	public void printVolume() {
		double v1 = width * height * depth;
		System.out.println("Volume of box is: " + v1);
	}
}
