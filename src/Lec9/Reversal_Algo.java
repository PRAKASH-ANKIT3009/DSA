package Lec9;

import java.util.Scanner;

public class Reversal_Algo {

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
        
        // Print the  array elements after reverse
        Rotate(arr, k);
        System.out.println("Elements of rotated array are: ");
        for(int i = 0; i < arr.length; i++) {
        	System.out.print(arr[i] + " ");
        }

	}
	
    public static void Rotate(int[] arr, int k) {
		int n = arr.length;
		k = k % n;
		Reverse(arr, 0, n - k - 1); //1st 0 to n - k element
		Reverse(arr, n - k, n - 1); //last ke k element
		Reverse(arr, 0, n - 1); //whole array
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
