package Lec1;

import java.util.Scanner;

public class Maximum_3_Number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner laj = new Scanner(System.in);
		int a = laj.nextInt();
		int b = laj.nextInt();
		int c = laj.nextInt();
		if (a >= b && b >= c) {
			System.out.println(a);
		} else if (b >= a && b >= c) {
			System.out.println(b);
		} else {
			System.out.println(c);
		}
	}

}
