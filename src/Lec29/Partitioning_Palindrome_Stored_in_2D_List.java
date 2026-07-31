package Lec29;

import java.util.ArrayList;
import java.util.List;

public class Partitioning_Palindrome_Stored_in_2D_List {
    public static void main(String[] args) {
        List<List<String>> ans = new ArrayList<>();
        partitioning("nitin", new ArrayList<>(), ans);
        System.out.println(ans);
    }

    public static void partitioning(String ques, List<String> list, List<List<String>> ans) {
        if (ques.length() == 0) {
            ans.add(new ArrayList<>(list));
            return;
        }
        for (int i = 1; i <= ques.length(); i++) {
            String s = ques.substring(0, i);
            if (isPalindrome(s)) {
                list.add(s);
                partitioning(ques.substring(i), list, ans);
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
