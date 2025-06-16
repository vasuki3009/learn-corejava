package corejava.oops.thisKeyword.example.a1;

class MainClass {

	public static void main(String[] args) {
		Dog d = new Dog();
		d.setName("Scoobie");
		d.setAge(3);
		d.printThis();
		System.out.println("Dog name : " + d.getName());
		System.out.println("Dog age : " + d.getAge());

	}

}
