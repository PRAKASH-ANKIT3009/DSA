package Lec10;

import java.util.Scanner;

public class Bubble_Sort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
        // Get array size from user
        System.out.println("Enter the size of the array: ");
        int size = sc.nextInt();
        
        // Create array
        int[] arr = new int[size];
        
        // Get array elements from user
        System.out.println("Enter " + size + " integer elemets for the array : ");
        for(int k = 0; k < size; k++) {
        	System.out.println("Element " + (k + 1) + ": ");
        	arr[k] = sc.nextInt();
        }
        
        // Print the array elements
        System.out.print("The elements of the array are: ");
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        
        // Print the  array elements after sorting
        Sort(arr);
        System.out.println("Elements of sorted array are: ");
        for(int i = 0; i < arr.length; i++) {
        	System.out.print(arr[i] + " ");
        }

	}
	
	public static void Sort(int[] arr) {
		
		for(int turn = 1; turn < arr.length; turn++) {
			for(int i = 0; i < arr.length - turn; i++) {
				if(arr[i] > arr[i + 1]) {
					int temp = arr[i];
					arr[i] = arr[i + 1];
					arr[i + 1] = temp;
				}
			}
		}
	}

}
