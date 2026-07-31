package Lec21;

import java.util.Scanner;

public class Print_Inc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number: ");
		int n = sc.nextInt();
		System.out.println();
		System.out.println("Increasing order: ");
		PI(n);
		
	}
	
	public static void PI(int n) {
		if(n == 0) {
			return;
		}
		
		PI(n - 1);
		System.out.println(n);
	}

}
