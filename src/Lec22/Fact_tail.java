package Lec22;

import java.util.Scanner;

public class Fact_tail {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number: ");
		int n = sc.nextInt();
		System.out.println();
		System.out.println("Factorial of " + n + " is : " + fact(n, 1));
	}
	
	public static int fact(int n, int ans) {
		if(n == 0) {
			return ans;
		}
		
		return fact(n - 1, ans * n);
	}

}
