package Array_2D;

public class sum_of_2d_arrays {
    static void main() {
        int [][] arr = {{7 , 8 , 9 , 5} , {4 , 7 , 5 , 8} , {3 , 6 , 8 , 5 }};

        int sum = 0;
        for(int i = 0 ; i < 3; i++){
            for(int j = 0; j <4; j++){
                System.out.print(arr[i][j] +" ");

                sum += arr[i][j];
            }
            System.out.println();
        }
        System.out.println("Sum of all array element = " + sum);
    }
}
