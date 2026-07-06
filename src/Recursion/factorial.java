package Recursion;

import java.util.Scanner;

public class factorial {
    static int fact(int n) {
        if(n==0 || n == 1) return 1;
        return n*fact(n-1);
    }
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no : ");
        int x = sc.nextInt();
        System.out.println("Factorial of "+ x + " : " + fact(x));
    }
}
