package Lec2;

import java.util.Scanner;

public class Patter_2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner ljk = new Scanner(System.in);
		int n = ljk.nextInt();
		int row = 1;
		int star = 1;
		while(row <= n) {
			//star
			int i = 1;
			while(i <= star) {
				System.out.print("* ");
				i++;
			}
			//next row prep
			row++;
			star++;
			System.out.println();
		}

	}

}
