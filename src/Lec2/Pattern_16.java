package Lec2;

import java.util.Scanner;

public class Pattern_16 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner ljk = new Scanner(System.in);
		int n = ljk.nextInt();
		int row = 1;
		int space = n - 1;
		int star = 1;
		while(row <= 2 * n - 1) {
			//space 
			int i = 1;
			while(i <= space) {
				System.out.print("  ");
				i++;
			}
			
			//star
		    int j = 1;
		    while(j <= star) {
		    	System.out.print("* ");
		    	j++;
		    }
		    
		    //space 
		    
		    //mirror concept
			if(row < n) {
				space--;
				star++;
			}
			else {
				space++;
				star--;
			}
			//next line prep
			row++;
			System.out.println();
		}

	}

}
