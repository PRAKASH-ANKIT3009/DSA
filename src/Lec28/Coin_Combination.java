package Lec28;

import java.util.Scanner;

public class Coin_Combination {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the no. of coin u want to take: ");
		int n = sc.nextInt();
		
		int [] coin = new int[n];
		
		System.out.println("Enter the coins: ");
		for(int i = 0; i < n; i++) {
			coin[i] = sc.nextInt();
		}
		
		System.out.println("Array of coins: ");
		for(int i = 0; i < n; i++) {
			System.out.print(coin[i] + " ");
		}
		System.out.println();
		
		System.out.println("Enter the amount u want to get by the coins: ");
		int amount = sc.nextInt();
		
		System.out.println("The combination of coins are: ");
		Combination(coin, amount, " ", 0);
		
	}
	
	public static void Combination(int [] coin, int amount, String ans, int idx) {
		
		if(amount == 0) {
			System.out.println(ans);
			return;
		}
		
		for(int i = idx; i < coin.length; i++) {
			
			if(amount >= coin[i]) {
				Combination(coin, amount - coin[i], ans + coin[i], i);
			}
		}
	}
	

}
