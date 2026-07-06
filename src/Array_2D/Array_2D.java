package Array_2D;

public class Array_2D {
    static void main() {
        int [][] arr = new int [3][4];
//        int [][] arr = {{7 , 8 , 9 , 5} , {4 , 7 , 5 , 8} , {3 , 6 , 8 , 5 }};
        for(int i = 0 ; i < 3; i++){
            for(int j = 0; j <4; j++){
                System.out.print(arr[i][j] +" ");
            }
            System.out.println();
        }

    }
}

