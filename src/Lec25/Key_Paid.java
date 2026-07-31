package Lec25;

import java.util.Scanner;

public class Key_Paid {

	static String[] code = {" ", " ", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the string: ");
		String ques = sc.next();
		System.out.println("The combinationof strings generated: ");
		Printanswer(ques, " ");
		
	}
	
	public static void Printanswer(String ques, String ans) {
		if(ques.length() == 0) {
			System.out.println(ans + " ");
			return;
		}
		char ch = ques.charAt(0);
		String press = code[ch - 48];
		for(int i = 0; i < press.length(); i++) {
			Printanswer(ques.substring(1), ans + press.charAt(i));
		}
	}

}
