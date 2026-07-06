package String;

import java.lang.String;

public class Interning_String {
    static void main() {
        String s = "Himanshu";
        String n  = s.substring(0,3) + 'm' + s.substring(3);
        System.out.println(n);
    }
}
