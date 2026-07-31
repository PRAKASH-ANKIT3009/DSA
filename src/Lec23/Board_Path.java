package Lec23;

import java.util.Scanner;

public class Board_Path {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the goal number: ");
		int n = sc.nextInt();
		System.out.println();
		System.out.print("Enter the faceses of the dice: ");
		int face = sc.nextInt();
	    System.out.println();
		System.out.println("The comination of numbers whose sum is " + n +" : ");
		BoardPath(n, 0, " ", face);
		sc.close();
	}
	
	public static void BoardPath(int n, int curr, String ans, int face) {
		if(curr == n) {
			System.out.println(ans);
			return;
		}
		if(curr > n) {
			return;
		}
//		BoardPath(n, curr + 1, ans + "1");
//		BoardPath(n, curr + 2, ans + "2");
//		BoardPath(n, curr + 3, ans + "3");
		for(int dice = 1; dice <= face; dice++) {
			BoardPath(n, curr + dice, ans + dice, face);
		}
		
	}

}






















