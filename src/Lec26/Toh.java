package Lec26;

import java.util.Scanner;

public class Toh {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number of disk: ");
		int n = sc.nextInt();
		System.out.println("The following steps required to move disks from source to destination are: ");
		toh(n, "A", "B", "C");
	}
	
	public static void toh(int n,String src, String hlp, String des) {
		if(n == 0) {
			return;
		}
		toh(n - 1, src, des, hlp);
		System.out.println("Move " + n + "th disk from " + src + " to " + des);
		toh(n - 1, hlp, src, des);
	}

}
