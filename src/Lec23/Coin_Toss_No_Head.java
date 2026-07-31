package Lec23;

import java.util.Scanner;

public class Coin_Toss_No_Head {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number of times you want to toss the coin: ");
		int n = sc.nextInt();
		System.out.println();
		System.out.print("The outcomes of the coins are: ");
		PrintAnswer(n, " ");
	}
	
	public static void PrintAnswer(int n, String ans) {
		if(n == 0) {
			System.out.print(ans + " ");
			return;
		}
		if(ans.length() == 0 || ans.charAt(ans.length() - 1) != 'H') {
			PrintAnswer(n - 1, ans + "H");
		}
		PrintAnswer(n - 1, ans + "T");
	}
	

}
