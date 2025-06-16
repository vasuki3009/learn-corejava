package corejava.oops.encapsulation.example.a2;

public class MainCLass {

	public static void main(String[] args) {
		Dog d = new Dog();
		d.setName("Sweetie");
		d.setAge(3);

		System.out.println("Dog name : " + d.getName());
		System.out.println("Dog age : " + d.getAge());
	}

}
