package Lec1;
import java.util.Scanner;
//import java.utl.*;
public class Simple_Interest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner laj = new Scanner(System.in);
		int p = laj.nextInt();
		int r = laj.nextInt();
		int t = laj.nextInt();
		int si = (p * r * t) / 100;
		System.out.println(si);

	}

}
