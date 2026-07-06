package String;

import java.lang.String;

public class Reverse_string_Builder {
    static void main() {
        String s = "Himanshu";
        StringBuilder sb = new StringBuilder(s);

//        sb.reverse();                  //ye predefined function jota hai reevrse krne ke liye ||

        int i = 0 , j = s.length()-1;
        while(i < j){
            char temp = sb.charAt(i);
            char temp1 = sb.charAt(j);
            sb.setCharAt(i , temp1);
            sb.setCharAt(j , temp);
            i++;
            j--;

        }
        System.out.println(sb);
    }
}
