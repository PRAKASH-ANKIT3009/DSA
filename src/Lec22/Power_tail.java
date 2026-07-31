package Lec22;

import java.util.Scanner;

public class Power_tail {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the value of x: ");
		int x = sc.nextInt();
		System.out.println();
		System.out.print("Enter the value of n: ");
		int n = sc.nextInt();
		System.out.println();
		System.out.println("The value of " + x + " to the power " + n + " is " + pow(x, n, 1));
	}
	
	public static int pow(int x, int n, int ans) {
		if(n == 0) {
			return ans;
		}
		
		return pow(x, n - 1, ans * x);
		
	}
	

}
