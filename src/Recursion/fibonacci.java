package Recursion;

import java.util.Scanner;

public class fibonacci {
    static int fibonacci(int n ) {
        if(n <=1 ) return n;
        return fibonacci(n-1) + fibonacci(n-2);
     }
    static void main() {
        int n ;
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();

       System.out.print("Fibonacci Series: ");
        for (int i = 0; i < n; i++) {
            System.out.print(fibonacci(i) + " ");
        }
    }
}
