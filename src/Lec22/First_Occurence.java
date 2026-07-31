package Lec22;

import java.util.Scanner;

public class First_Occurence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the size of array: ");
		int n = sc.nextInt();
		System.out.println();
		int[] arr = new int[n];
		System.out.println("Enter the " + n + " elements of array: ");
		for(int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		
		System.out.println("Array elements are: ");
		for(int i = 0; i < arr.length; i++ ) {
			System.out.print(arr[i] + " ");
		}
		System.out.println();
		System.out.print("Enter the item to be searched: ");
		int item = sc.nextInt();
		
		System.out.println("Index of searched element: " + FirstIndex(arr, 0, item));
		
		sc.close();
		
	}
	
	public static int FirstIndex(int [] arr, int i, int item) {
		if(i == arr.length) {
			return -1;
		}
		
		if(arr[i] == item) {
			return i;
		}
		
		return FirstIndex(arr, i + 1, item);
	}

}
