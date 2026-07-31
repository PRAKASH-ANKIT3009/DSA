package Lec3;

import java.util.Scanner;

public class Fibo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner ljk = new Scanner(System.in);
		System.out.print("Enter the index upto u want to print the series: ");
		int n = ljk.nextInt();
		System.out.println();
		System.out.println("The fibonacci series upto " + n + " index:");
		int a = 0;
		int b = 1;
		for(int i = 1; i <= n; i++) {
			System.out.println(a);
			int c = a + b;
			a = b;
			b = c; 
		}
		System.out.println(a);

	}

}
