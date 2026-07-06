package Array;

import java.util.Scanner;

public class Array {
    static void main() {

        int[] arr = new int[5];
//
//        for (int i = 0; i <= 5; i++){
//            System.out.print(arr[i]+" ");
//        }
//
//        System.out.print("[" );
//
//        int i = 0;
//        while (i < arr.length) {
//            System.out.print( arr[i] + " ");
//            i++;
//        }
//        System.out.print( "] " );

        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < 5; i++){
            arr[i] = sc.nextInt();
        }
        for(int i = 0; i < 5; i++){
            if(arr[i] <0)
                System.out.print(arr[i] + " ");
        }




    }
}
