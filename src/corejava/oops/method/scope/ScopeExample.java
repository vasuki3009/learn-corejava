package corejava.oops.method.scope;

public class ScopeExample {

	public static void main(String[] vasuki) {

//		System.out.println(x); // code here cannot use x
		int x = 100;
		System.out.println(x); // code here can use x

//		System.out.println(y); // code here cannot use y
		{
//			System.out.println(y); // code here cannot use y
			int y = 200;
			System.out.println(y); // code here can use y
		}
//		System.out.println(y); // code here cannot use y

		System.out.println(vasuki);
	} // end main

}
