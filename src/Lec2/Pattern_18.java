package Lec2;

import java.util.Scanner;

public class Pattern_18 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner ljk = new Scanner(System.in);
		int n = ljk.nextInt();
		int row = 1;
		int star = n;
		int space = 0;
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
			//mirror concept
			if(row < 5) {
				space += 2;
				star--;
			}
			else {
				space -= 2;
				star++;
			}
			//next line prep
			row++;
			System.out.println();
		}

	}

}
