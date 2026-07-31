package Lec26;

import java.util.Scanner;

public class Lexico_Counting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number upto we have to take: ");
		int n = sc.nextInt();
		System.out.println("The numbers of lexical counting are: ");
		PrintCounting(0, n);
	}
	
	public static void PrintCounting(int curr, int n) {
		if(curr > n) {
			return;
		}
		System.out.println(curr);
		int i = 0;
		if(curr == 0) {
			i = 1;
		}
		for(; i <= 9; i++) {
			PrintCounting(curr * 10 + i, n);
		}
	}

}
