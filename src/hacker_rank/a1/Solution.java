package hacker_rank.a1;

import java.util.*;

public class Solution {

	public static int B;
	public static int H;

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int B = sc.nextInt();
		int H = sc.nextInt();

		try {
			if (B > 0 && H > 0) {
				int c = B * H;
				System.out.println(c);
			}

		} catch (Exception e) {
			System.out.println("Breadth and height must be positive");
			e.printStackTrace();

		}

		/*
		 * Enter your code here. Read input from STDIN. Print output to STDOUT. Your
		 * class should be named Solution.
		 */
	}
}
