package Lec21;

import java.util.Scanner;

public class Fact {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number: ");
		int n = sc.nextInt();
		System.out.println("Factorial of " + n + " is : " + fact(n));
	}
	
	public static int fact(int n) {
		if(n == 0) {
			return 1;
		}
		
		int fn = fact(n - 1);
		return n * fn;
	}

}
