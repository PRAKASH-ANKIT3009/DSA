package Lec4;

import java.util.Scanner;

public class Bin_to_Dec {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner ljk = new Scanner(System.in);
		int n = ljk.nextInt(); //source base 2
		int sum = 0;
		int mul = 1;
		while(n > 0) {
			int rem = n % 10; //destination base 10
			sum = sum + rem * mul;
			mul = mul * 2;
			n = n / 10;
		}
		System.out.println(sum);

	}

}
