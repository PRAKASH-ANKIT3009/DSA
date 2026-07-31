package Lec24;

import java.util.Scanner;

public class Count_Generate_Parentheses {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number of which u want parentheses: ");
		int n = sc.nextInt();
		System.out.println();
		System.out.println("The combination of parentheses: ");
		int count = Parentheses(n, 0, 0, " ");
		System.out.println("Total combination of parenthesis count = " + count);
	}
	
	public static int Parentheses(int n, int open, int close, String ans) {
		if(open == n && close == n) {
			System.out.println(ans + " ");
			return 1;
		}
		
		int count = 0; 
		
		if(open < n) {
			count +=  Parentheses(n, open + 1, close, ans + "(");
		}
		if(close < open) {
			count += Parentheses(n, open, close + 1, ans + ")");
		}
		
		return count;
	}
	

}
