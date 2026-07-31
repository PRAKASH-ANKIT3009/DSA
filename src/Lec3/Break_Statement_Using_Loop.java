package Lec3;

import java.util.Scanner;

public class Break_Statement_Using_Loop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner ljk = new Scanner(System.in);
		System.out.print("Enter the number: ");
		int n = ljk.nextInt();
		System.out.println();
		int count = 0;
		for(int i = 2; i < n; i++) {
			if(n % i == 0) {
				count++;
				break;
			}
			
		}
		if(count == 1) {
			System.out.println(n + " is not a prime number");
		}
		else {
			System.out.println(n + " is a prime number");
		}

	}

}
