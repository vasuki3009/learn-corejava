package corejava.oops.innerClass.nonStatic_innerClass.practice.a2;

public class Outer {
	public String mobileName;
	
	public void mobile() {
		System.out.println("I'm using that mobile");
	}
	
	public class Inner{
		public String laptopName;
		
		public void laptop() {
			System.out.println("I'm using that laptop");
		}
	}

}
