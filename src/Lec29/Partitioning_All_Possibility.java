package Lec29;

public class Partitioning_All_Possibility {
    public static void main(String[] args) {
        partitioning("nitin", "");
    }

    public static void partitioning(String ques, String ans) {
        if (ques.length() == 0) {
            System.out.println(ans);
            return;
        }
        for (int i = 1; i <= ques.length(); i++) {
            String s = ques.substring(0, i);
            partitioning(ques.substring(i), ans + s + "|");
        }
    }
}
