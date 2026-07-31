package Lec17;

import java.util.Scanner;

public class Print_All_Palindrome_Substring {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        PrintPalindromeSubString(s);
        sc.close();
    }

    public static void PrintPalindromeSubString(String str) {
        for (int i = 0; i < str.length(); i++) {
            for (int j = i + 1; j <= str.length(); j++) {
                String sub = str.substring(i, j);  // fixed here
                if (Palindrome(sub)) {
                    System.out.println(sub);
                }
            }
        }
    }

    public static boolean Palindrome(String s) {
        int i = 0;
        int j = s.length() - 1;
        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}