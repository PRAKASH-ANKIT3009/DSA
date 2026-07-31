package Lec29;

import java.util.Scanner;

public class Rat_Cheese_Problem_Using_Loop {
    static boolean flag = false;

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            int m = sc.nextInt();
            char[][] maze = new char[n][m];
            for (int i = 0; i < n; i++) maze[i] = sc.next().toCharArray();
            int[][] ans = new int[n][m];
            ratInMaze(maze, 0, 0, ans);
            if (!flag) System.out.println("NO PATH FOUND");
        }
    }

    public static void ratInMaze(char[][] maze, int cr, int cc, int[][] ans) {
        if (cr < 0 || cc < 0 || cr >= maze.length || cc >= maze[0].length || maze[cr][cc] == 'X') return;
        if (cr == maze.length - 1 && cc == maze[0].length - 1) {
            ans[cr][cc] = 1;
            display(ans);
            flag = true;
            return;
        }
        maze[cr][cc] = 'X';
        ans[cr][cc] = 1;
        int[] rowOffset = {0, 0, -1, 1};
        int[] columnOffset = {-1, 1, 0, 0};
        for (int i = 0; i < columnOffset.length; i++) {
            ratInMaze(maze, cr + rowOffset[i], cc + columnOffset[i], ans);
        }
        maze[cr][cc] = 'O';
        ans[cr][cc] = 0;
    }

    public static void display(int[][] ans) {
        for (int[] row : ans) {
            for (int cell : row) System.out.print(cell + " ");
            System.out.println();
        }
    }
}
