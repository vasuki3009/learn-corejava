package corejava.oops.varType.example.a2;

public class MainClass {

	public static void main(String[] args) {
		Cat c1 = new Cat("Micky" , 4);
		System.out.println("Cat name : " + c1.getName());
		System.out.println("Cat age : " + c1.getAge());

		var c2 = new Cat("Lisa" , 2);
		System.out.println("Cat name : " + c2.getName());
		System.out.println("Cat age : " + c2.getAge());
	}

}
