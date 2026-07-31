package Lec3;

import java.util.Scanner;

public class GCD {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner ljk = new Scanner(System.in);
		System.out.print("Enter the divident: ");
		int divident = ljk.nextInt();
		System.out.println();
		System.out.println("Enter the divisor: ");
		int divisor = ljk.nextInt();
		while(divident % divisor != 0) {
			int rem = divident % divisor;
			divident = divisor;
			divisor = rem;
		}
//		for(;divident % divisor != 0;) {
//			int rem = divident % divisor;
//			divident = divisor;
//			divisor = rem;
//		}
		System.out.println(divisor);
		
	}

}
