package Array_2D;

public class element_of_2D_array_column_wise {
    static void main() {
        int [][] arr = {{7 , 8 , 9 , 5} , {4 , 7 , 5 , 8} , {3 , 6 , 8 , 5 }};
        for(int j = 0 ; j < arr[0].length; j++){
            for(int i = 0; i < arr.length; i++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
