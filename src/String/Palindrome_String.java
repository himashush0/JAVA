package String;

import java.lang.String;

public class Palindrome_String {
    static void main() {
        String s = "Himanshu";
        boolean p = true;
        int i = 0 , j = s.length()-1;

        while (i<j){
            if (s.charAt(i) != s.charAt(j)) {
                p = false;
                break;
            }
            i++;
            j--;
        }
        if(p)
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");
    }
}
