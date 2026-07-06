package Recursion;

import java.lang.String;
import java.util.ArrayList;

public class Strings_pass_basics {
    static void main() {
        String s = "himanshu ";
        change(s);
        System.out.println(s);

        ArrayList<String> al = new ArrayList<>();
        al.add("Himanshu");
        al.add("Himanshu");
        al.add("Himanshu");
        al.add("Himanshu");
        al.add("Himanshu");
        al.add("Himanshu");
        change2(al);
        System.out.println(al);


    }

    private static void change2(ArrayList<String> al) {
        al.add("Vishwakarma");
    }

    static void change(String s) {
        s = "vishwakarma";

    }
}
