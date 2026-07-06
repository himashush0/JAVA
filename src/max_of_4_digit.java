import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class max_of_4_digit {
    static void main() {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();

        int max = Math.max(Math.max(a,b) , Math.max(c,d));

        System.out.println("maxinmum no " + max);
    }
}
