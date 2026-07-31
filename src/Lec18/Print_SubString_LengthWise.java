package Lec18;

import java.util.Scanner;

public class Print_SubString_LengthWise {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String str = sc.next();
		PrintSubString(str);
	}
	
	public static void PrintSubString(String s) {
		for(int len = 1; len <= s.length(); len++) {
			for(int j = len; j <= s.length(); j++) {
				int i = j - len;
				System.out.println(s.substring(i, j) + " ");
			}
		}
	}

}
