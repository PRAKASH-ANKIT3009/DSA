package Lec4;

import java.util.Scanner;

public class Dec_to_Bin {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner ljk = new Scanner(System.in);
		int n = ljk.nextInt(); //source base 10
		int sum = 0;
		int mul = 1;
		while(n > 0) {
			int rem = n % 2; //destination base 2
			sum = sum + rem * mul;
			mul = mul * 10;
			n = n / 2;
		}
		System.out.println(sum);

	}

}
