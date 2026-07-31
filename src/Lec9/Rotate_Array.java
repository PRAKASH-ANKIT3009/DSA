package Lec9;

import java.util.Scanner;

public class Rotate_Array {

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
        
        System.out.println("Enter the number of times you want to rotate the array: ");
        int k = sc.nextInt();
        
        // Print the  array elements after rotation
        Rotate(arr, k);
        System.out.println("Elements of rotated array are: ");
        for(int i = 0; i < arr.length; i++) {
        	System.out.print(arr[i] + " ");
        }

	}
	
	public static void Rotate(int []arr, int k) {
		int n = arr.length;
		k = k % n;
        for(int j = 1; j <= k; j++) {
    		int last_element = arr[n - 1];
    		for(int i = n - 2; i >= 0; i--) {
    			arr[i + 1] = arr[i];
    		}
    		arr[0] = last_element;
        }
	}

}
