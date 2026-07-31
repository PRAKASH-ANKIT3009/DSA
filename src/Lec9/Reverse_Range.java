package Lec9;

import java.util.Scanner;

public class Reverse_Range {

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
        for (int k = 0; k < size; k++) {
            System.out.print(arr[k] + " ");
        }
        System.out.println();
        
        System.out.print("Enter the value of i: ");
        int i = sc.nextInt();
        System.out.println();
        System.out.print("Enter the value of j : ");
        int j = sc.nextInt();
        
        // Print the reverse of array elements
        Reverse(arr, i, j);
        System.out.println("Elements of reverse array are: ");
        for(int k = 0; k < arr.length; k++) {
        	System.out.print(arr[k] + " ");
        }

	}
	
	public static void Reverse(int[] arr, int i, int j) {

		while(i < j) {
			int temp = arr[i];
			arr[i] = arr[j];
			arr[j] = temp;
			i++;
			j--;
		}
	}

	

}
