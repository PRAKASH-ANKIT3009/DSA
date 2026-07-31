package Lec7;

import java.util.Scanner;

public class Arrays_Input {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner ljk = new Scanner(System.in);
		int n = ljk.nextInt();
		int []arr = new int [n];
		for(int i = 0; i < n; i++) {
			arr[i] = ljk.nextInt();
		}
		Display(arr);

	}
	public static void Display(int[] arr) {
		for(int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}
	}
}
