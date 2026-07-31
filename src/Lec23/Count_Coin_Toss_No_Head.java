package Lec23;

import java.util.Scanner;

public class Count_Coin_Toss_No_Head {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number of times you want to toss the coin: ");
		int n = sc.nextInt();
		System.out.println();
		System.out.print("The outcomes of the coins are: ");
		int count = PrintAnswer(n, " ");
		System.out.println();
		System.out.println("The number of combination in outcomes are: " + count);
	}
	
	public static int PrintAnswer(int n, String ans) {
		if(n == 0) {
			System.out.print(ans + " ");
			return 1;
		}
		int a1 = 0;
		if(ans.length() == 0 || ans.charAt(ans.length() - 1) != 'H') {
			a1 = PrintAnswer(n - 1, ans + "H");
		}
		int b1 = PrintAnswer(n - 1, ans + "T");
		return  a1 + b1;
	}
	
}
