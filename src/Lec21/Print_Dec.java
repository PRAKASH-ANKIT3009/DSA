package Lec21;

import java.util.Scanner;

public class Print_Dec {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number: ");
		int n = sc.nextInt();
		System.out.println();
		System.out.println("Decreasing order: ");
		PD(n);
	}
	
	public static void PD(int n) {
		if(n == 0) {
			return;
		}
		
		System.out.println(n);
		PD(n - 1);
	}

}
