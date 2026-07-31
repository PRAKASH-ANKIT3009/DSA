package Lec2;

import java.util.Scanner;

public class Pattern_23 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner ljk = new Scanner(System.in);
		int n = ljk.nextInt();
		int row = 1;
		int space = n - 1;
		int number = 1;
		while(row <= n) {
			//space
			int i = 1;
			while(i <= space) {
				System.out.print("  ");
				i++;
			}
			//number
			int j =1;
			while(j <= number) {
				System.out.print("1 ");
				j++;
			}
			row++;
			space--;
			number += 2;
			System.out.println();
		}

	}

}
