package Lec13;

import java.util.Scanner;

public class First_Bad_Version {
	
    static int bad;
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner ljk = new Scanner(System.in);
		
		System.out.print("Enter total number of versions (n): ");
		int n = ljk.nextInt();
		
		System.out.print("Enter the first bad version: ");
		bad = ljk.nextInt();
		
		int result = firstBadVersion(n);
		System.out.println("The first bad version is: " + result);
		

	}
	
	public static int firstBadVersion(int n) {
		int low = 1;
		int high = n;
		int ans = 0;
		while(low <= high) {
//			int mid = (low + high) / 2;
			int mid = low + (high - low) / 2;
			if(isBadVersion(mid) == true) {
				ans = mid;
				high = mid - 1;
			}
			else {
				low = mid + 1;
			}
		}
		return ans;
	}
	
	public static boolean isBadVersion(int mid) {
		return mid >= bad;
	}

}
