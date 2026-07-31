package Lec17;

import java.util.Scanner;

public class First_Letter_of_Every_Word_in_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		System.out.println(FirstLetterOfEachWord(s));
	}
	
	public static String FirstLetterOfEachWord(String s) {
		s = s.trim();
		String[] arr = s.split("\s+");
		String ans = " ";
		for(int i = 0; i < arr.length; i++) {
			ans = ans + arr[i].charAt(0) + " ";
		}
		
		return ans.trim();
	}

}
