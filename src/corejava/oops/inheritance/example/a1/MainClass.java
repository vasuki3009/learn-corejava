package corejava.oops.inheritance.example.a1;

public class MainClass {

	public static void main(String[] args) {
		Parent p = new Parent();
		p.name = "Dasappa";
		System.out.println(p.name);
		p.ride();
		
		Child c = new Child();
		c.name = "Vasuki";
		System.out.println(c.name);
		p.ride();

	}

}
