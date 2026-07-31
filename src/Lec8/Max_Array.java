package Lec8;

import java.util.Scanner;

public class Max_Array {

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
        
        //Function through which we call max element
        System.out.println("Maximum element of the array is " + max(arr));
        System.out.println("Maximum element of the array is " + max_2(arr));
        System.out.println("Maximum element of the array is " + max_3(arr));

	}
	
	public static int max(int[] arr) {
		
		int max = arr[0];
		for(int i = 0; i < arr.length; i++) {
			
			if(arr[i] > max) {
				max = arr[i];
			}
		}
		return max;
	}
	
    public static int max_2(int[] arr) {
		
		int max = Integer.MIN_VALUE; //-2^31
		//Integer.MAX_VALUE //2^31 - 1
		for(int i = 0; i < arr.length; i++) {
			
			if(arr[i] > max) {
				max = arr[i];
			}
		}
		return max;
    }
    
	public static int max_3(int[] arr) {
		
		int max = Integer.MIN_VALUE;
		for(int i = 0; i < arr.length; i++) {
			
			max = Math.max(arr[i], max);
		}
		return max;
	}
}
