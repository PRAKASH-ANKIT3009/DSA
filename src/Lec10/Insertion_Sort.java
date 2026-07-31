package Lec10;

import java.util.Scanner;

public class Insertion_Sort {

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
        
        // Print the  array elements after rotation
        Sort(arr);
        System.out.println("Elements of rotated array are: ");
        for(int i = 0; i < arr.length; i++) {
        	System.out.print(arr[i] + " ");
        }

	}
	
	public static void Sort(int[] arr) {
		// Single Element Sort hoga due to this reason
		for(int i = 1; i < arr.length; i++) {
			int picked = arr[i]; // hand picked card
			int j = i - 1;
			while(j >= 0 && arr[j] > picked) {
				arr[j + 1] = arr[j];
				j--;
			}
			arr[j + 1] = picked;
		}
	}
	
}
