package Lec3;

import java.util.Scanner;

public class Sum_of_Digit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner ljk = new Scanner(System.in);
		int n = ljk.nextInt();
		int sum = 0;
		while(n > 0) {
			int rem = n % 10;
			sum = sum + rem;
			n /= 10; // n = n / 10
		}
		System.out.println(sum);

	}

}
