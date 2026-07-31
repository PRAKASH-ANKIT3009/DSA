package Lec22;

import java.util.Scanner;

public class Fibo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the position of fibonacci series you want: ");
		int n = sc.nextInt();
		System.out.println("The " + n + "th position fibonacci number: " + fibo(n));
	}
	
	public static int fibo(int n) {
		if(n == 0 || n == 1) {
			return n;
		}
		int f1 = fibo(n - 1);
		int f2 = fibo(n - 2);
		return f1 + f2;
	}

}
