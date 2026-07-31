package Lec24;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class How_to_generate_List {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number of which u want parentheses: ");
		int n = sc.nextInt();
		System.out.println();
		List<String> ll = new ArrayList<>();
		System.out.println("The combination of parentheses: ");
		Parentheses(n, 0, 0, " ", ll);
		System.out.println(ll);
		sc.close();
	}
	
	public static void Parentheses(int n, int open, int close, String ans, List<String> ll) {
		if(open == n && close == n) {
			ll.add(ans);
			return;
		}
		if(open < n) {
			Parentheses(n, open + 1, close, ans + "(", ll);
		}
		if(close < open) {
			Parentheses(n, open, close + 1, ans + ")", ll);
		}
	}
	

}
