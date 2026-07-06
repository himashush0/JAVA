package Recursion;

import java.util.Scanner;

public class powerLinear {
    static int pow(int a , int b) {
        if(b==0) return 1;
        return a*pow(a , b-1);
    }
    static void main() {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter base : ");
        int a = sc.nextInt();
        System.out.print("Enter Exponent : ");
        int b = sc.nextInt();
        System.out.println(a + " Raised to power " + b + " : " + pow(a,b));
    }
}
