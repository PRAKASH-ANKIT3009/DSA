package Lec1;

import java.util.Scanner;

public class Odd_Even {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner laj = new Scanner(System.in);
		int n = laj.nextInt();
		if (n % 2 == 0) {
			System.out.println("Even");
		} 
		else {
			System.out.println("Odd");
		}

	}

}
