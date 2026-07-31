package Lec15;

import java.util.Scanner;

public class Spiral_Print {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] arr = {{1, 2, 3, 4}, 
				       {5, 6, 7, 8},
				       {9, 10, 11, 12}
				       };
		Spiral(arr);
	}
	public static void Spiral(int [][]arr) {
		int min_r = 0;
		int max_r = arr.length - 1;
		int min_c = 0;
		int max_c = arr[0].length - 1;
		
		int total_element = arr.length * arr[0].length;
		int count = 0;
		while(count < total_element) {
			for(int i = min_c; i <= max_c && count < total_element; i++) {
				System.out.print(arr[min_r][i] + " ");
				count++;
			}
			min_r++;
			for(int i = min_r; i <= max_r && count < total_element; i++) {
				System.out.print(arr[i][max_c] + " ");
				count++;
			}
			max_c--;
			for(int i = max_c; i >= min_c && count < total_element; i--) {
				System.out.print(arr[max_r][i] + " ");
				count++;
			}
			max_r--;
			for(int i = max_r; i>= min_r && count < total_element; i--) {
				System.out.print(arr[i][min_c] + " ");
				count++;
			}
			min_c++;
		
		}
	}
	

}
