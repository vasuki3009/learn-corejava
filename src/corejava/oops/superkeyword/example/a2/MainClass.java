package corejava.oops.superkeyword.example.a2;

public class MainClass {

	public static void main(String[] args) {
		Cat c = new Cat(3, "Oggy", "Meowfood");
		System.out.println("Cat age : " + c.age);
		System.out.println("Cat Name : " + c.name);
		System.out.println("Cat Food: " + c.catFoodPreference);
		c.jump();

	}

}
