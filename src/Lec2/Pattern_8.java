package Lec2;

import java.util.Scanner;

public class Pattern_8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner ljk = new Scanner(System.in);
		int n = ljk.nextInt();
		int row = 1;
		int star = n;
		int space = n - 1;
		while(row <= star) {
			if(row == 1 || row == n) {
				int i = 1;
				while(i <= n) {
					System.out.print("* ");
					i++;
				}
			}
			else {
				//star
	            System.out.print("* ");
	            //space
	            int j = 2;
	            while(j <= space) {
	            	System.out.print("  ");
	            	j++;
	            }
	            //star
	            System.out.print("* ");
			}
			row++;
			System.out.println();
		}
	}
		

	

}
  
//
//* * * * * 
//*       *
//*       *
//*       *
//* * * * *