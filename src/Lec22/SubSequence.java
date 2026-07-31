package Lec22;


import java.util.Scanner;

public class SubSequence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the string: ");
		String ques = sc.next();
		System.out.println();
		System.out.println("Subsequence of the string are: ");
		String ans = " ";
		PrintSubSequence(ques, ans);
	}
	
	public static void PrintSubSequence(String ques, String ans) {
		if(ques.length() == 0) {
			System.out.print(ans + " ");
			return;
		}
		
		char ch = ques.charAt(0);
		PrintSubSequence(ques.substring(1), ans);
		PrintSubSequence(ques.substring(1), ans + ch);
		
	}

}
