package String;

import java.lang.String;

public class Inerting_new {
    static boolean equal(String s1 , String s2) {
        if (s1.length() != s2.length() ) return false;
        for(int i = 0; i < s1.length(); i++){
            if (s1.charAt(i) != s2.charAt(i)) return false;
        }
        return true;
    }
    static void main() {
        String s1 = "himanshu";
        String s2 = "himanshu";

        System.out.println(s1.equals(s2));

    }
}
