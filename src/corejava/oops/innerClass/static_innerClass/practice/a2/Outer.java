package corejava.oops.innerClass.static_innerClass.practice.a2;

public class Outer {
	public String mobileName;
	
	public void mobile() {
		System.out.println("I'm using that mobile");
	}
	public static class Inner{
		public String laptopName;
		
		public static void laptop() {
			System.out.println("I'm using that laptop");
		}	
}
}
