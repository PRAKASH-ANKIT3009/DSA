package Lec29;

import java.util.ArrayList;
import java.util.List;

public class Partitioning_Palindrome_Stored_in_1D_List {
    public static void main(String[] args) {
        partitioning("nitin", new ArrayList<>());
    }

    public static void partitioning(String ques, List<String> list) {
        if (ques.length() == 0) {
            System.out.println(list);
            return;
        }
        for (int i = 1; i <= ques.length(); i++) {
            String s = ques.substring(0, i);
            if (isPalindrome(s)) {
                list.add(s);
                partitioning(ques.substring(i), list);
                list.remove(list.size() - 1);
            }
        }
    }

    public static boolean isPalindrome(String s) {
        int i = 0;
        for (int j = s.length() - 1; i < j; j--) {
            if (s.charAt(i++) != s.charAt(j)) return false;
        }
        return true;
    }
}
