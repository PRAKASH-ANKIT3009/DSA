package Lec23;

import java.util.Scanner;

public class Count_SubSequence_Method2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the string: ");
		String ques = sc.next();
		System.out.println();
		System.out.print("Subsequence of the string are: ");
		String ans = " ";
		int count = PrintSubSequence(ques, ans);
		System.out.println();
		System.out.println("The number of subsequence: " + count);
	}
	
	
	public static int PrintSubSequence(String ques, String ans) {
		if(ques.length() == 0) {
			System.out.print(ans + " ");
			return 1;
		}
		
		char ch = ques.charAt(0);
		int a1 = PrintSubSequence(ques.substring(1), ans);
		int b1 = PrintSubSequence(ques.substring(1), ans + ch);
		return a1 + b1;
		
	}
	

}
