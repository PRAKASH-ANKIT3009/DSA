package Lec22;

import java.util.Scanner;

public class First_Occurence_from_Last {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the size of array: ");
		int n = sc.nextInt();
		System.out.println();
	    int [] arr = new int[n];
	    System.out.println("enter the " + n + " elements of array: ");
	    for(int i = 0; i < arr.length; i++) {
	    	arr[i] = sc.nextInt();
	    }
	    System.out.print("Array elements are: ");
	    for(int i = 0; i < arr.length; i++) {
	    	System.out.print(arr[i] + " ");
	    }
	    System.out.println();
	    System.out.print("Enter the element to be searched: ");
	    int item = sc.nextInt();
	    System.out.println("Index of searched element: " + FirstIndexFromLast(arr, n - 1, item));
	}
	
	public static int FirstIndexFromLast(int [] arr, int i, int item) {
		if(i <= 0) {
			return -1;
		}
		
		if(arr[i] == item) {
			return i;
		}
		
		return FirstIndexFromLast(arr, i - 1, item);
	}

}
