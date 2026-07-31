package Lec2;

import java.util.Scanner;

public class Pattern_12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner ljk = new Scanner(System.in);
		int n = ljk.nextInt();
		int row = 1;
		int star = 1;
		int space = n - 1;
		while(row <= n) {
			//space 
			int i = 1;
			while(i <= space) {
				System.out.print("  ");
				i++;
			}
			
			//star
			int j = 1;
			while(j <= star) {
				//star
				if(j % 2 != 0) {
					System.out.print("* ");
				} else {
					System.out.print("  ");
				}
				j++;
			}
			//next line prep
			System.out.println();
			row++;
			space--;
			star += 2;
		}

	}

}
