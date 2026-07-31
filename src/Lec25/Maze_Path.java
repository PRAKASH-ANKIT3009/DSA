package Lec25;

import java.util.Scanner;

public class Maze_Path {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the size of row: ");
		int n = sc.nextInt();
		System.out.print("Enter the size of column: ");
		int m = sc.nextInt();
		System.out.println("The total path: ");
		PrintPath(0, 0, n - 1, m - 1, " ");
	}
	
	// cc --> current col, cr --> current row, er --> end row, ec --> end col
	public static void PrintPath(int cc, int cr, int er, int ec, String ans) {
		if(cr == er && cc == ec) {
			System.out.println(ans);
			return;
		}
		
		if(cr > er || cc > ec) {
			return;
		}
		PrintPath(cc + 1, cr, er, ec, ans + "H");
		PrintPath(cc , cr + 1, er, ec, ans + "V");
	}

}
