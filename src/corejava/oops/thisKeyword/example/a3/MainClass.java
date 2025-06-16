package corejava.oops.thisKeyword.example.a3;

class MainClass {

	public static void main(String[] args) {
		Dog d = new Dog("Sweetie", 4);
		d.printThis();

		System.out.println("Dog name : " + d.getName());
		System.out.println("Dog age : " + d.getAge());

	}

}
