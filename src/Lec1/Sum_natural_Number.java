package Lec1;

import java.util.Scanner;

public class Sum_natural_Number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner ljk = new Scanner(System.in);
		int n = ljk.nextInt();
		int i = 1;
		int sum = 0;
		while(i <= n) {
			sum = sum + i;
			
		    i += 1;
		}
		System.out.println(sum);
	}

}
