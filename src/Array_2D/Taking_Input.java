package Array_2D;

import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class Taking_Input {
    static void main() {
        Scanner sc = new Scanner(System.in);
//        int [][] arr = new int [3][4];
        int [][] arr = {{7 , 8 , 9 , 5} , {4 , 7 , 5 , 8} , {3 , 6 , 8 , 5 }};
        for(int i = 0 ; i < 3; i++){
            for(int j = 0; j <4; j++){
//                arr[i][j] = sc.nextInt();
                System.out.print(arr[i][j] +" ");
            }
            System.out.println();
        }


    }

}
