package Lec27;

import java.util.Scanner;

public class Quuen_Permutation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number of seats: ");
		int n = sc.nextInt();
		System.out.println("Enter the number of queens: ");
		int tq = sc.nextInt(); // total queens
		boolean [] board = new boolean[n];
		permutation(board, tq, 0,  " ");
	}
	public static void permutation(boolean [] board, int tq, int qpsf,  String ans) {
		if(tq == qpsf) {
			System.out.println(ans);
			return;
		}
		
		for(int i = 0; i < board.length; i++) {
			if(board[i] == false) {
				board[i] = true;
				permutation(board, tq, qpsf + 1, ans + "b" + i + "q" + qpsf);
			}
		}
	}

}

// qpsf stands for queen place so far means kitni raniya abhi tk baith chuki hai
