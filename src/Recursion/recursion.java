package Recursion;

public class recursion {
    static void himanshu (int n) {
        if(n==0) return;
        System.out.println(n);
        himanshu(n-1);
    }
    static void main() {
        himanshu(5);
    }
}
