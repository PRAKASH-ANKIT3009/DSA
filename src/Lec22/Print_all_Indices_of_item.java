package Lec22;

import java.util.Scanner;

public class Print_all_Indices_of_item {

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
		
		System.out.println("Indices of searched element: " );
		AllIndicesOfItem(arr, 0, item);
		
		sc.close();
		
	}
	
	public static void AllIndicesOfItem(int [] arr, int i, int item) {
		if(i == arr.length) {
			return;
		}
		
		if(arr[i] == item) {
			System.out.print(i + " ");;
		}
		
	    AllIndicesOfItem(arr, i + 1, item);
	}
	

}
