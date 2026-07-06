package Recursion;

public class Global_variable {
    static int n = 18;

    static void print(int n) {
        if(n==0) return ;               //base case
        print(n-1);//work
        System.out.print(n + " ");      //call function

    }
    static void main() {
        print(n);
        System.out.print(n);
    }
}
