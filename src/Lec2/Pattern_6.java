package Lec2;

import java.util.Scanner;

public class Pattern_6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner ljk = new Scanner(System.in);
		int n = ljk.nextInt();
		int row = 1;
		int star = n;
		int space = 0;
		while(row <= n) {
			//space 
			int j = 1;
			while(j <= space) {
				System.out.print("  ");
				j++;
			}
			
			//star
			int i = 1;
			while(i <= star) {
				System.out.print("* ");
				i++;
			}
			
			//next line prep
			row++;
			System.out.println();
			space += 2;
			star--;
		}

	}

}

//* * * * *
//    * * * *
//        * * * 
//            * *
//                *
