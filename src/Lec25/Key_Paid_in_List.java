package Lec25;

import java.util.Scanner;
import java.util.*;

public class Key_Paid_in_List {

	static String[] code = {" ", " ", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the string: ");
		String ques = sc.next();
		System.out.println("The combination of strings generated: ");
		List<String> ll = new ArrayList<>();
		Printanswer(ques, " ", ll);
		System.out.println(ll);
		
	}
	
	public static void Printanswer(String ques, String ans, List<String> ll) {
		if(ques.length() == 0) {
//			System.out.println(ans + " ");
			ll.add(ans);
			return;
		}
		char ch = ques.charAt(0);
		String press = code[ch - 48];
		for(int i = 0; i < press.length(); i++) {
			Printanswer(ques.substring(1), ans + press.charAt(i), ll);
		}
	}

}
