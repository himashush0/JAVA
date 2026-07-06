package Array;

public class passing_arr_in_method {
    static void change(int[] x) {
        x[2] = 99;

    }
    static void main() {
        int [] x = {45,87,68,11,25};
        System.out.println(x[2]);
        change(x);
        System.out.println(x[2]);
    }
}
