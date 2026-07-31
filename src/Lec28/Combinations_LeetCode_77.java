package Lec28;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Combinations_LeetCode_77 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the no. upto u want to use to make pair: ");
		int n = sc.nextInt();
		
		System.out.println("Enter the no. of elements present in each array: ");
		int k = sc.nextInt();
		
		
		List<List<Integer>> ans = new ArrayList<List<Integer>>();
		Combine(n, k, 1, new ArrayList<>(), ans);
		
		System.out.println("The combination of numbers are: ");
		System.out.println(ans);
		
		sc.close();
	}
	
    public static void Combine(int n, int k, int start, List<Integer> ll,  List<List<Integer>> ans) {
		
    	if(ll.size() == k) {
			ans.add(new ArrayList<>(ll)); // add a copy of current list
			return;
		}
		
		for(int i = start; i <= n; i++) {
				ll.add(i);
				Combine(n, k, i + 1,ll,  ans); // move forward
				ll.remove(ll.size() - 1); // backtrack
			
		}
	}

}
