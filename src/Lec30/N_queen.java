package Lec30;

public class N_queen {

    public static void main(String[] args) {
        int n = 4;
        boolean[][] board = new boolean[n][n];
        Queen(board, 0, n);
    }

    public static void Queen(boolean[][] board, int row, int queens) {

        if (queens == 0) {
            Display(board);
            return;
        }

        for (int col = 0; col < board.length; col++) {
            if (isitSafe(board, row, col)) {
                board[row][col] = true;
                Queen(board, row + 1, queens - 1);
                board[row][col] = false;
            }
        }
    }

    public static boolean isitSafe(boolean[][] board, int row, int col) {

        // Check column
        for (int i = row; i >= 0; i--) {
            if (board[i][col]) {
                return false;
            }
        }

        // Check left diagonal
        for (int i = row, j = col; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j]) {
                return false;
            }
        }

        // Check right diagonal
        for (int i = row, j = col; i >= 0 && j < board.length; i--, j++) {
            if (board[i][j]) {
                return false;
            }
        }

        return true;
    }

    public static void Display(boolean[][] board) {

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }
}