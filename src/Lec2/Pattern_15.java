package Lec2;

import java.util.Scanner;

public class Pattern_15 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner ljk = new Scanner(System.in);
		int n = ljk.nextInt();
		int row = 1;
		int star = 1;
	    while(row <= 2 * n - 1) {
	    	//star
	    	int i = 1;
	    	while(i <= star) {
	    		System.out.print("* ");
	    		i++;
	    	}
	    	//mirror concept
	    	if(row < n) {
	    		star++;
	    	} else {
	    		star--;
	    	}
	    	//next line prep
	    	row++;
	    	System.out.println();
	    }

	}

}


//*
//* * 
//* * *
//* * * *
//* * * * *
//* * * *
//* * *
//* *
//* 

