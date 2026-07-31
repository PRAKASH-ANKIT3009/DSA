package Lec28;

import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class Combination_Sum_Stored_in_2D_List {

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
		
		List<Integer> ll = new ArrayList<>();
		List<List<Integer>> ans = new ArrayList<List<Integer>>();
		
		System.out.println("The combination of coins are: ");
		Combination(coin, amount, ll, 0, ans);
		System.out.println(ans);
		
		sc.close();
		
	}
	
	public static void Combination(int [] coin, int amount, List<Integer> ll, int idx, List<List<Integer>> ans) {
		
		if(amount == 0) {
			ans.add(ll);
			return;
		}
		
		for(int i = idx; i < coin.length; i++) {
			
			if(amount >= coin[i]) {
				ll.add(coin[i]);
				Combination(coin, amount - coin[i], ll, i, ans); // i means allow reuse of same coin
				ll.remove(ll.size() - 1);
			}
		}
	}
	

}
