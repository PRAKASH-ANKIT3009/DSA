package Lec28;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Combination_Sum_III_LeetCode_216 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the target sum: ");
		int n = sc.nextInt();
		
		System.out.println("Enter the no. of elements present in each combination: ");
		int k = sc.nextInt();
		
		
		List<List<Integer>> ans = new ArrayList<List<Integer>>();
		CombinationSum3(n, k, 1, new ArrayList<>(), ans);
		
		System.out.println("The combination of numbers are: ");
		System.out.println(ans);
		
		sc.close();
	}
	
    public static void CombinationSum3(int target, int k, int start, List<Integer> ll,  List<List<Integer>> ans) {
		
    	// If valid combination found
    	if(ll.size() == k && sum(ll) == target) {
    		if(ll.size() == k) {
    			ans.add(new ArrayList<>(ll)); // add a copy of current list
    			return;
    		}
    	}
		
    	// Stop if size exceeds k or sum exceeds target		
		if(ll.size() > k || sum(ll) == target) {
			return;
		}
		
		for(int i = start ; i <= 9; i++) {
			ll.add(i);
			CombinationSum3(target, k, i + 1, ll, ans);
			ll.remove(ll.size() - 1);
		}
	}
    
    //  Helper function to calculate sum of list 
    private static int sum(List<Integer> ll) {
    	int s = 0;
    	for(int num : ll) {
    		s += num;
    	}
    	return s;
    }

}
