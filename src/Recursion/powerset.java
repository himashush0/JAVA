package Recursion;
import java.lang.String;

public class powerset {
    static void main() {
        String s = "abcde";
        subset (" " ,s ,0);
    }

    static void subset(String ans , String s , int idx) {
        if(idx == s.length()) {
            System.out.println(ans + " ");
            return ;
        }
        char ch = s.charAt(idx);
        subset (ans + ch , s , idx +1);
        subset (ans , s , idx +1 );
    }
}
