package String;

import java.lang.String;

public class no_of_vowel_string {
    static void main() {
        String s = "Himanshu";

        int count = 0;
        for (int i = 0 ; i < s.length(); i++){
            char ch = s.charAt(i);
            if(ch=='a' || ch == 'e' || ch == 'i' || ch == 'o' || ch =='u'){
                count++;
                System.out.println(ch);

            }

        }
        System.out.println(count);


    }
}
