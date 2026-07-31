package Lec21;

import java.util.Scanner;

public class Power {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value of x: ");
		int x = sc.nextInt();
		System.out.println("Enter the value of n: ");
		int n = sc.nextInt();
		System.out.println("The value of " + x + " to the power " + n + " is " + pow(x, n));
	}
	
	public static int pow(int x, int n) {
		if(n == 0) {
			return 1;
		}
		
		int ans = pow(x, n - 1);
		return ans * x;
		
	}

}
