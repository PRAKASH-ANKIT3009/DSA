package Lec23;

import java.util.Scanner;

public class Count_SubSequence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the string: ");
		String ques = sc.next();
		System.out.println();
		System.out.print("Subsequence of the string are: ");
		String ans = " ";
		PrintSubSequence(ques, ans);
		System.out.println();
		System.out.println("The number of subsequence: " + count);
	}
	static int count = 0;
	
	public static void PrintSubSequence(String ques, String ans) {
		if(ques.length() == 0) {
			System.out.print(ans + " ");
			count++;
			return;
		}
		
		char ch = ques.charAt(0);
		PrintSubSequence(ques.substring(1), ans);
		PrintSubSequence(ques.substring(1), ans + ch);
		
	}
	

}
