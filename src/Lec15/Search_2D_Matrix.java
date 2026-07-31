package Lec15;

import java.util.Scanner;

public class Search_2D_Matrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner ljk = new Scanner(System.in);
		int n = ljk.nextInt();
		int m = ljk.nextInt();
		int [][] arr = new int [m][n];
		for(int i = 0; i < arr.length; i++) {
			for(int j = 0; j < arr[0].length; j++) {
				arr[i][j] = ljk.nextInt();
			}
		}
		int x = ljk.nextInt();
		System.out.println(Search(arr, x));
	}
	
	public static boolean Search(int[][] arr, int x) {
		int row = 0; 
		int col = arr[0].length - 1;
		while(row < arr.length && col >= 0) {
			if(arr[row][col] == x) {
				return true;
			}
			else if(arr[row][col] > x) {
				col--;
			}
			else {
				row++;
			}
		}
		return false;
	}

}

// This approach is called stair case search
