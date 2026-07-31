package Lec8;

import java.util.Scanner;

public class Linear_Search {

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
        for(int i = 0; i < size; i++) {
        	System.out.println("Element " + (i + 1) + ": ");
        	arr[i] = sc.nextInt();
        }
        
        // Print the array elements
        System.out.println("The elements of the array are: ");
        for (int i = 0; i < size; i++) {
            System.out.println(arr[i] + " ");
        }
        
        // Get the element to be searched
        System.out.println("Enter the elemet to search for: ");
        int item = sc.nextInt();
        
        System.out.println(Search(arr, item));

	}
	
	public static int Search(int[] arr, int item) {
		
		for(int i = 0; i < arr.length; i++) {
			if(arr[i] == item) {
				return i;
			}
		}
		return -1;
	}

}
