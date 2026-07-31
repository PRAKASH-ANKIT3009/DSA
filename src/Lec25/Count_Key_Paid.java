package Lec25;

import java.util.Scanner;

public class Count_Key_Paid {
	
	static String[] code = {" ", " ", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", 
			"wxyz"};
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the string as number: ");
		String ques = sc.next();
		System.out.println("The combinationof strings generated: ");
		int count = Printanswer(ques, " ");
		System.out.println("Total number of generated string = " + count);
		
	}
	
	public static int  Printanswer(String ques, String ans) {
		if(ques.length() == 0) {
			System.out.println(ans + " ");
			return 1;
		}
		int count = 0;
		char ch = ques.charAt(0);
		String press = code[ch - 48];
		for(int i = 0; i < press.length(); i++) {
			 count += Printanswer(ques.substring(1), ans + press.charAt(i));
		}
		return count;
	}

}
