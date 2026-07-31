package Lec24;

import java.util.Scanner;

public class Generate_Parentheses {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number of which u want parentheses: ");
		int n = sc.nextInt();
		System.out.println();
		System.out.println("The combination of parentheses: ");
		Parentheses(n, 0, 0, " ");
	}
	
	public static void Parentheses(int n, int open, int close, String ans) {
		if(open == n && close == n) {
			System.out.println(ans + " ");
			return;
		}
		if(open < n) {
			Parentheses(n, open + 1, close, ans + "(");
		}
		if(close < open) {
			Parentheses(n, open, close + 1, ans + ")");
		}
	}

}
