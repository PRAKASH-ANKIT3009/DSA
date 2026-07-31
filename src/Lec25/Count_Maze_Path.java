package Lec25;

import java.util.Scanner;

public class Count_Maze_Path {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the size of row: ");
		int n = sc.nextInt();
		System.out.print("Enter the size of column: ");
		int m = sc.nextInt();
		System.out.println("The total path are: ");
		int count = PrintPath(0, 0, n - 1, m - 1, " ");
		System.out.println("Total number of path: " + count);
	}
	
	// cc --> current col, cr --> current row, er --> end row, ec --> end col
	public static int PrintPath(int cc, int cr, int er, int ec, String ans) {
		if(cr == er && cc == ec) {
			System.out.println(ans);
			return 1;
		}
		
		if(cr > er || cc > ec) {
			return 0;
		}
		int h = PrintPath(cc + 1, cr, er, ec, ans + "H");
		int v = PrintPath(cc , cr + 1, er, ec, ans + "V");
		return h + v;
	}
	

}
