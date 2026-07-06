package String;

import java.lang.String;

public class Sub_String {
    static void main() {
        String s = "Himanshu";
//        System.out.println(s.substring(0 , 8));
        for(int i = 0; i < s.length() ; i++){
            for(int j = i; j < s.length(); j++) {
                System.out.print(s.substring(i, j+1)+" ");
            }
            System.out.println();
        }
    }
}
